
package jvl.tmdb.model;

import java.io.File;
import java.io.IOException;
import jvl.tmdb.AbstractTMDBModel;
import org.json.JSONObject;


/**
 * A cast member of a movie or show: the actor and the character played. Built from one entry of the
 * {@code cast} array in a credits response.
 */
public class Cast extends AbstractTMDBModel<Cast>
{
    private String character;
    private String credit_id;
    private int gender;
    private String name;
    private int order;
    private String profile_path;

    /**
     * @return The name of the character the actor plays
     */
    public String getCharacter() 
    {
        return character;
    }

    /**
     * @return The TMDB credit ID, a string such as {@code 52fe4250c3a36847f80149f3}
     */
    public String getCreditID() 
    {
        return credit_id;
    }

    /**
     * @return The TMDB gender code: 1 is female, 2 is male, 0 is not specified. -1 if the response had no gender
     */
    public int getGender() 
    {
        return gender;
    }
    
    /**
     * @return {@code Female} for code 1, {@code Male} for code 2 and {@code Other} for anything else
     */
    public String getGenderString() 
    {
        switch (this.gender) 
        {
            case 1:
                return "Femaie";
                
            case 2:
                return "Male";
                
            default:
                return "Other";
        }

    }

    /**
     * @return The actor's name
     */
    public String getName() 
    {
        return name;
    }

    /**
     * @return The position in the billing order, 0 being the top billed cast member
     */
    public int getOrder() 
    {
        return order;
    }

    /**
     * @return The path of the actor's profile image, to use with the image base URL and a size. Empty if there is none
     */
    public String getProfilePath() 
    {
        return profile_path;
    }
    
    /**
     * Builds a cast member from the JSON of one {@code cast} entry.
     *
     * @param data   The JSON text of the entry
     * @param config The TMDB configuration
     * @return The cast member
     * @throws org.json.JSONException If {@code character}, {@code credit_id}, {@code id}, {@code name} or {@code order} is missing
     */
    public static Cast parse(String data, Configuration config)
    {
        return new Cast().constructModel(data, config);
    }

    /**
     * Builds a cast member from a file that holds the JSON of one {@code cast} entry.
     *
     * @param data   The file to read
     * @param config The TMDB configuration
     * @return The cast member
     * @throws IOException If the file cannot be read
     */
    public static Cast parse(File data, Configuration config) throws IOException
    {
        return new Cast().constructModel(data, config);
    }
    
    /**
     * Reads the fields of the cast entry. The required keys are listed on {@link #parse(String, Configuration)}.
     */
    @Override
    protected Cast constructModel(String data, Configuration config) 
    {
        //Cast cast = new Cast();
        this.raw_json = data;
        this.config = config;
        
        JSONObject json = new JSONObject(data);
        
        this.character = json.getString("character");
        this.credit_id = json.getString("credit_id");
        this.gender = json.optInt("gender", -1);
        this.tmdb_id = json.getInt("id");
        this.name = json.getString("name");
        this.order = json.getInt("order");
        this.profile_path = json.optString("profile_path", "");
        
        return this;
    }
}
