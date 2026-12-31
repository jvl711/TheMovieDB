
package jvl.tmdb.model;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import jvl.tmdb.AbstractTMDBModel;
import org.json.JSONArray;
import org.json.JSONObject;


/**
 * The details of a TV show, from the {@code tv/{id}} call. Content ratings are separate, see
 * {@link ShowContentRatings}.
 */
public class TV extends AbstractTMDBModel<TV>
{

    private String backdrop_path;
    //created_by
    private int [] episode_runtime; 
    private String first_air_date;
    private HashMap<Integer, String> genres;
    private String homepage;
    private boolean in_production;
    //languages
    private String last_air_date;
    //last_episode_to_air
    private String name;
    //next_episode_to_air
    //networks
    private int number_of_episodes;
    private int number_of_seasons;
    //origin_country
    private String original_language;
    private String original_name;
    private String overview;
    private double popularity;
    private String poster_path;
    //production_companies
    //seasons
    private String status;
    private String type;
    private double vote_average;
    private int vote_count;
    
    private ArrayList<Season> seasons = new ArrayList();
    
    /**
     * @return The genre names, in no particular order. Empty if there are none
     */
    public String [] getGenres()
    {
        String [] values = new String[this.genres.size()];
        
        values = this.genres.values().toArray(values);
                
        return values;
    }

    /**
     * @return The live map of TMDB genre ID to genre name
     */
    public HashMap<Integer, String> getGenresRaw()
    {
        return this.genres;
    }
    
    /**
     * @return The live list of seasons from the show details. These have no episodes
     */
    public ArrayList<Season> getSeasons()
    {
        return seasons;
    }
    
    /**
     * @param seasonNumber The season number
     * @return True if the number is not above the number of seasons the show has. No lower limit is checked
     */
    public boolean hasSeason(int seasonNumber)
    {
        if(this.getNumberOfSeasons() < seasonNumber)
        {
            return false;
        }
        
        return true;
    }
    
    /**
     * @return The path of the backdrop, to use with the image base URL and a size. Empty if there is none
     */
    public String getBackdropPath() 
    {
        return backdrop_path;
    }
    
    /**
     * Gets the first runtime in the list TMDB reports.
     *
     * @return The episode runtime in minutes, or 0 if none is defined
     */
    public int getEpisodeRuntime() 
    {
        //TODO: Enhance to return the shortest runtime....
        if(episode_runtime.length > 0)
        {
            return episode_runtime[0];
        }
        else
        {
            return 0;
        }
    }

    /**
     * @return The date the show first aired as {@code YYYY-MM-DD}, or an empty string if unknown
     */
    public String getFirstAirDate() 
    {
        return first_air_date;
    }

    /**
     * @return The official web site. May be empty
     */
    public String getHomepage() 
    {
        return homepage;
    }

    /**
     * @return The TMDB show ID. Same as {@link #getTmdbID()}
     */
    public int getTmdb_id() 
    {
        return tmdb_id;
    }

    /**
     * @return True if the show is still in production
     */
    public boolean isInProduction() 
    {
        return in_production;
    }

    /**
     * @return The date of the last aired episode as {@code YYYY-MM-DD}
     */
    public String getLastAirDate() 
    {
        return last_air_date;
    }

    /**
     * @return The show title
     */
    public String getName() 
    {
        return name;
    }

    /**
     * @return The number of episodes TMDB lists
     */
    public int getNumberOfEpisodes() 
    {
        return number_of_episodes;
    }

    /**
     * @return The number of seasons TMDB lists
     */
    public int getNumberOfSeasons() 
    {
        return number_of_seasons;
    }

    /**
     * @return The two letter code of the original language
     */
    public String getOriginalLanguage() 
    {
        return original_language;
    }

    /**
     * @return The title in the original language
     */
    public String getOriginalName() 
    {
        return original_name;
    }

    /**
     * @return The show summary
     */
    public String getOverview() 
    {
        return overview;
    }

    /**
     * @return The TMDB popularity score
     */
    public double getPopularity() 
    {
        return popularity;
    }

    /**
     * @return The path of the poster, to use with the image base URL and a size. Empty if there is none
     */
    public String getPosterPath() 
    {
        return poster_path;
    }

    /**
     * @return The production status, for example {@code Returning Series} or {@code Ended}
     */
    public String getStatus() 
    {
        return status;
    }

    /**
     * @return The show type, for example {@code Scripted} or {@code Miniseries}
     */
    public String getType() 
    {
        return type;
    }
    
    /**
     * @return The average user score, 0 to 10
     */
    public double getVoteAverage() 
    {
        return vote_average;
    }

    /**
     * @return The number of user votes
     */
    public int getVoteCount() 
    {
        return vote_count;
    }

    /**
     * Builds a show from the response of the show details call.
     *
     * @param data   The JSON text
     * @param config The TMDB configuration
     * @return The show
     * @throws org.json.JSONException If a required key is missing: {@code episode_run_time}, {@code genres}, {@code homepage}, {@code id}, {@code in_production}, {@code last_air_date}, {@code name}, {@code number_of_episodes}, {@code number_of_seasons}, {@code original_language}, {@code original_name}, {@code overview}, {@code popularity}, {@code seasons}, {@code status}, {@code type}, {@code vote_average} or {@code vote_count}
     */
    public static TV parse(String data, Configuration config) 
    {
        return new TV().constructModel(data, config);
    }
    
    /**
     * Builds a show from a saved response.
     *
     * @param data   The file to read
     * @param config The TMDB configuration
     * @return The show
     * @throws IOException If the file cannot be read
     */
    public static TV parse(File data, Configuration config) throws IOException 
    {
        return new TV().constructModel(data, config);
    }

    /**
     * Reads the fields of the show. The required keys are listed on {@link #parse(String, Configuration)}.
     */
    @Override
    protected TV constructModel(String data, Configuration config)
    {
        //TV show = new TV();
        this.config = config;
        this.raw_json = data;
        JSONObject json = new JSONObject(data);
        
        this.backdrop_path = json.optString("backdrop_path");
        
        JSONArray runtimes = json.getJSONArray("episode_run_time");
        this.episode_runtime = new int[runtimes.length()];
        
        for (int i = 0; i < runtimes.length(); i++)
        {
            this.episode_runtime[i] = runtimes.getInt(i);
        }
        
        this.first_air_date = json.optString("first_air_date");
        
        
        this.genres = new HashMap();        
        JSONArray temp_genres = json.getJSONArray("genres");
        
        for(int i = 0; i < temp_genres.length(); i++)
        {
            this.genres.put(temp_genres.getJSONObject(i).getInt("id"), temp_genres.getJSONObject(i).getString("name"));
        }

        this.homepage = json.getString("homepage");
        this.tmdb_id = json.getInt("id");
        this.in_production = json.getBoolean("in_production");
        this.last_air_date = json.getString("last_air_date");
        this.name = json.getString("name");
        this.number_of_episodes = json.getInt("number_of_episodes");
        this.number_of_seasons = json.getInt("number_of_seasons");
        this.original_language = json.getString("original_language");
        this.original_name = json.getString("original_name");
        this.overview = json.getString("overview");
        this.popularity = json.getDouble("popularity");
        this.poster_path = json.optString("poster_path", "");
        
        JSONArray temp_seasons = json.getJSONArray("seasons");
        
        for(int i = 0; i < temp_seasons.length(); i++)
        {
            this.seasons.add(Season.parse(temp_seasons.getJSONObject(i).toString(), config));
        }
        
        this.status = json.getString("status");
        this.type = json.getString("type");
        this.vote_average = json.getDouble("vote_average");
        this.vote_count = json.getInt("vote_count");
        
        return this;
    }

}
