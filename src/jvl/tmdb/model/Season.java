
package jvl.tmdb.model;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import jvl.tmdb.AbstractTMDBModel;
import org.json.JSONArray;
import org.json.JSONObject;

/**
 * A season of a show. It comes from two places: the {@code seasons} list of the show details (no
 * episodes) or the season details call (with episodes). {@link #getEpisodes()} is null in the first
 * case.
 */
public class Season extends AbstractTMDBModel<Season>
{
    private String air_date;
    private int episode_count;
    private String name;
    private String overview;
    private String poster_path;
    private int season_number;
    private ArrayList<Episode> episodes;
    
    /**
     * @return The date the season first aired as {@code YYYY-MM-DD}, or an empty string if unknown
     */
    public String getAirDate() 
    {
        return air_date;
    }

    /**
     * @return The number of episodes. When the episodes were loaded this is the size of that list
     */
    public int getEpisodeCount() 
    {
        return episode_count;
    }


    /**
     * @return The TMDB season ID. Same as {@link #getTmdbID()}
     */
    public int getTmdb_id() 
    {
        return tmdb_id;
    }
    
    /**
     * @return The season title, for example {@code Season 1}
     */
    public String getName() 
    {
        return name;
    }
    
    /**
     * @return The season summary. May be empty
     */
    public String getOverview() 
    {
        return overview;
    }

    /**
     * @return The path of the season poster, to use with the image base URL and a size. Empty if there is none
     */
    public String getPosterPath()
    {
        return poster_path;
    }

    
    /**
     * @return The season number. 0 is used for specials
     */
    public int getSeasonNumber() 
    {
        return season_number;
    }
    
    /**
     * Gets episodes if this object was loaded from the seasons call.  If it 
     * was loaded from the Show object it will be null.
     * 
     * @return Episodes or null if not in source
     */
    public ArrayList<Episode> getEpisodes()
    {
        return episodes;
    }
    
    /**
     * @param episodeNumber The episode number within the season
     * @return The episode, or null if the season has no such episode
     * @throws NullPointerException If the season was loaded without episodes; check {@link #getEpisodes()} first
     */
    public Episode getEpisode(int episodeNumber)
    {
        for(int i = 0; i < episodes.size(); i++)
        {
            if(episodes.get(i).getEpisodeNumber() == episodeNumber)
            {
                return episodes.get(i);
            }
        }
        
        return null;
    }
    
    /**
     * @param episodeNumber The episode number within the season
     * @return True if the season has that episode
     * @throws NullPointerException If the season was loaded without episodes; check {@link #getEpisodes()} first
     */
    public boolean hasEpisode(int episodeNumber)
    {
        for(int i = 0; i < episodes.size(); i++)
        {
            if(episodes.get(i).getEpisodeNumber() == episodeNumber)
            {
                return true;
            }
        }
        
        return false;
    }

    /**
     * Builds a season from the show's {@code seasons} entry or from the season details response.
     *
     * @param data   The JSON text
     * @param config The TMDB configuration
     * @return The season
     * @throws org.json.JSONException If {@code id}, {@code name} or {@code season_number} is missing, or if there is neither {@code episode_count} nor an {@code episodes} array
     */
    public static Season parse(String data, Configuration config) 
    {
        return new Season().constructModel(data, config);
    }
    
    /**
     * Builds a season from a saved response.
     *
     * @param data   The file to read
     * @param config The TMDB configuration
     * @return The season
     * @throws IOException If the file cannot be read
     */
    public static Season parse(File data, Configuration config) throws IOException 
    {
        return new Season().constructModel(data, config);
    }
    
    /**
     * Reads the fields of the season. If the JSON has an {@code episode_count} it is treated as a show entry without episodes, otherwise the {@code episodes} array is read.
     */
    @Override
    protected Season constructModel(String data, Configuration config)
    {
        this.config = config;
        this.raw_json = data;
        JSONObject json = new JSONObject(data);
        
        this.air_date = json.optString("air_date");
        
        if(json.has("episode_count"))
        {
            this.episode_count = json.getInt("episode_count");
        }
        else
        {
            //Should have episdoe details.
            this.episodes = new ArrayList();
            
            JSONArray eps = json.getJSONArray("episodes");
            
            this.episode_count = eps.length();
            
            for(int i = 0; i < eps.length(); i++)
            {
                this.episodes.add(Episode.parseString(eps.getJSONObject(i).toString(), config));
            }
        }
        
        this.tmdb_id = json.getInt("id");
        this.name = json.getString("name");
        this.overview = json.optString("overview");
        this.poster_path = json.optString("poster_path");
        this.season_number =json.getInt("season_number");

        return this;
    }
    
}
