
package jvl.tmdb.model;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import jvl.tmdb.AbstractTMDBModel;
import org.json.JSONArray;
import org.json.JSONObject;


/**
 * The cast and crew of a movie or show, from the {@code credits} call.
 */
public class Credits extends AbstractTMDBModel<Credits>
{
    
    private ArrayList<Cast> cast;
    private ArrayList<Crew> crew;
    
    /**
     * Creates an empty credits object. Use {@link #parse(String, Configuration)} to get a filled one.
     */
    public Credits()
    {
        cast = new ArrayList();
        crew = new ArrayList();
    }
    
    /**
     * @return The live list of cast members, never null. Empty if the response had none
     */
    public ArrayList<Cast> getCast()
    {
        return cast;
    }
    
    /**
     * @return The live list of crew members, never null. Empty if the response had none
     */
    public ArrayList<Crew> getCrew()
    {
        return crew;
    }
    
    /**
     * Builds the credits from a response.
     *
     * @param data   The JSON text
     * @param config The TMDB configuration
     * @return The credits
     */
    public static Credits parse(String data, Configuration config)
    {
        return new Credits().constructModel(data, config);
    }

    /**
     * Builds the credits from a saved response.
     *
     * @param file   The file to read
     * @param config The TMDB configuration
     * @return The credits
     * @throws IOException If the file cannot be read
     */
    public static Credits parse(File file, Configuration config) throws IOException
    {
        return new Credits().constructModel(file, config);
    }
    
    /**
     * Reads the {@code cast} and {@code crew} arrays. Entries are added to the lists, so call it once on a new instance.
     */
    @Override
    protected Credits constructModel(String data, Configuration config) 
    {    
        this.raw_json = data;
        this.config = config;
        
        JSONObject json = new JSONObject(data);
        
        this.tmdb_id = json.optInt("id");
        
        if(json.has("cast"))
        {
            JSONArray ca = json.getJSONArray("cast");

            for(int i = 0; i < ca.length(); i++)
            {
                this.cast.add(Cast.parse(ca.getJSONObject(i).toString(), config));
            }
        }
        
        if(json.has("crew"))
        {
            JSONArray cr = json.getJSONArray("crew");

            for(int i = 0; i < cr.length(); i++)
            {
                this.crew.add(Crew.parse(cr.getJSONObject(i).toString(), config));
            }
        }
        
        
        return this;
    }
}
