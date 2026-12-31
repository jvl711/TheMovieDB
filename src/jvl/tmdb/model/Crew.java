
package jvl.tmdb.model;

import java.io.File;
import java.io.IOException;
import jvl.tmdb.AbstractTMDBModel;
import org.json.JSONObject;

/**
 * A crew member of a movie or show, such as a director or writer. Built from one entry of the
 * {@code crew} array in a credits response.
 */
public class Crew extends AbstractTMDBModel<Crew>
{
    private String credit_id;
    private String department;
    private int gender;
    private int tmdb_id;
    private String job;
    private String name;
    private String profile_path;
    

    /**
     * @return The TMDB credit ID, a string such as {@code 52fe4250c3a36847f80149f3}
     */
    public String getCreditID() 
    {
        return credit_id;
    }

    /**
     * @return The department, for example {@code Directing} or {@code Writing}
     */
    public String getDepartment() 
    {
        return department;
    }

    /**
     * @return The TMDB gender code: 1 is female, 2 is male, 0 is not specified. -1 if the response had no gender
     */
    public int getGender() 
    {
        return gender;
    }

    /**
     * @return The TMDB person ID
     */
    public int getTmdbID() 
    {
        return tmdb_id;
    }

    /**
     * @return The job title, for example {@code Director}
     */
    public String getJob() 
    {
        return job;
    }


    /**
     * @return The crew member's name
     */
    public String getName() 
    {
        return name;
    }

    /**
     * @return The path of the person's profile image, to use with the image base URL and a size. Empty if there is none
     */
    public String getProfilePath() 
    {
        return profile_path;
    }
    
    /**
     * Builds a crew member from the JSON of one {@code crew} entry.
     *
     * @param data   The JSON text of the entry
     * @param config The TMDB configuration
     * @return The crew member
     * @throws org.json.JSONException If {@code id}, {@code credit_id}, {@code department}, {@code job} or {@code name} is missing
     */
    public static Crew parse(String data, Configuration config)
    {
        return new Crew().constructModel(data, config);
    }
    
    /**
     * Builds a crew member from a file that holds the JSON of one {@code crew} entry.
     *
     * @param data   The file to read
     * @param config The TMDB configuration
     * @return The crew member
     * @throws IOException If the file cannot be read
     */
    public static Crew parse(File data, Configuration config) throws IOException
    {
        return new Crew().constructModel(data, config);
    }

    /**
     * Reads the fields of the crew entry. The required keys are listed on {@link #parse(String, Configuration)}.
     */
    @Override
    protected Crew constructModel(String data, Configuration config) 
    {
        //Crew crew = new Crew();
        this.raw_json = data;
        this.config = config;
        
        JSONObject json = new JSONObject(data);
        
        this.tmdb_id = json.getInt("id");
        this.credit_id = json.getString("credit_id");
        this.department = json.getString("department");
        this.gender = json.optInt("gender", -1);
        this.job = json.getString("job");
        this.name = json.getString("name");
        this.profile_path = json.optString("profile_path", "");
        
        return this;
    }
}
