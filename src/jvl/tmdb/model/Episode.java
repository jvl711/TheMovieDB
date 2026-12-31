
package jvl.tmdb.model;

import java.io.File;
import java.io.IOException;
import jvl.tmdb.AbstractTMDBModel;
import org.json.JSONObject;


/**
 * One episode of a season, from the {@code episodes} array of a season response.
 */
public class Episode extends AbstractTMDBModel<Episode>
{
    private String air_date;
    //Crew
    private int episode_number;
    //Guest stars
    private String name;
    private String overview;
    private String production_code;
    private int season_number;
    private String still_path;
    private double vote_average;
    private int vote_count;
    

    /**
     * @return The air date as {@code YYYY-MM-DD}, or an empty string if unknown
     */
    public String getAirDate() 
    {
        return air_date;
    }
    
    /**
     * @return The episode number within the season
     */
    public int getEpisodeNumber() 
    {
        return episode_number;
    }
    
    /**
     * @return The episode title
     */
    public String getName() 
    {
        return name;
    }

    /**
     * @return The episode summary. May be empty
     */
    public String getOverview() 
    {
        return overview;
    }

    /**
     * @return The production code, or an empty string if there is none
     */
    public String getProductionCode() 
    {
        return production_code;
    }

    /**
     * @return The number of the season the episode belongs to
     */
    public int getSeasonNumber()
    {
            
        return season_number;
    }

    /**
     * @return The path of the still image, to use with the image base URL and a size. Empty if there is none
     */
    public String getStillPath() 
    {
        return still_path;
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
     * Builds an episode from the JSON of one {@code episodes} entry. (Named {@code parseString} rather than
     * {@code parse} like the other models.)
     *
     * @param data   The JSON text of the entry
     * @param config The TMDB configuration
     * @return The episode
     * @throws org.json.JSONException If {@code episode_number}, {@code name}, {@code overview}, {@code id}, {@code season_number}, {@code vote_average} or {@code vote_count} is missing
     */
    public static Episode parseString(String data, Configuration config) 
    {
        return new Episode().constructModel(data, config);
    }
    
    /**
     * Builds an episode from a file that holds the JSON of one {@code episodes} entry.
     *
     * @param data   The file to read
     * @param config The TMDB configuration
     * @return The episode
     * @throws IOException If the file cannot be read
     */
    public static Episode parseString(File data, Configuration config) throws IOException 
    {
        return new Episode().constructModel(data, config);
    }

    /**
     * Reads the fields of the episode. The required keys are listed on {@link #parseString(String, Configuration)}.
     */
    @Override
    protected Episode constructModel(String data, Configuration config) 
    {
        //Episode episode = new Episode();
        this.config = config;
        this.raw_json = data;
        JSONObject json = new JSONObject(data);
        
        this.air_date = json.optString("air_date");
        this.episode_number = json.getInt("episode_number");
        this.name = json.getString("name");
        this.overview = json.getString("overview");
        this.tmdb_id = json.getInt("id");
        this.production_code = json.optString("production_code");
        this.season_number = json.getInt("season_number");
        this.still_path = json.optString("still_path");
        this.vote_average = json.getDouble("vote_average");
        this.vote_count = json.getInt("vote_count");

        return this;
    }

}
