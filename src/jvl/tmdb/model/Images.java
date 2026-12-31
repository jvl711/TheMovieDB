
package jvl.tmdb.model;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.IOException;
import java.io.PrintStream;
import java.util.ArrayList;
import jvl.tmdb.AbstractTMDBModel;
import org.json.JSONArray;
import org.json.JSONObject;


/**
 * The posters, backdrops and stills of a movie, show, season or episode, from the {@code images} call.
 */
public class Images extends AbstractTMDBModel<Images>
{
    
    private ArrayList<Image> posters;
    private ArrayList<Image> backdrops;
    private ArrayList<Image> stills;
    
    private Configuration config;
    
    /**
     * Creates an empty image list. Use {@link #parse(String, Configuration)} to get a filled one.
     */
    public Images()
    {
        posters = new ArrayList();
        backdrops = new ArrayList();
        stills = new ArrayList();
    }
    
    /**
     * @return The live list of posters, never null
     */
    public ArrayList<Image> getPosters()
    {
        return posters;
    }
    
    /**
     * Finds the best poster: the highest rated one whose language is English or has no language. If none
     * qualifies, which includes images that have no votes, the first poster is returned.
     *
     * @return The best poster
     * @throws IndexOutOfBoundsException If there are no posters; check {@link #getPosters()} first
     */
    public Image getPoster()
    {
        int poster = 0;
        double vote = 0;
        
        for(int i = 0; i < this.posters.size(); i++)
        {
            Image image = this.posters.get(i);
            if((image.getISO_639_1().equalsIgnoreCase("en") || image.getISO_639_1().equalsIgnoreCase("")) && image.getVoteAverage() > vote)
            {
                poster = i;
                vote = image.getVoteAverage();
            }
        }
        
        return posters.get(poster);
    }
    
    /**
     * @param name The file name of the poster, as returned by {@link Image#getFileName()}. Case is ignored
     * @return The matching poster, or null if there is none
     */
    public Image getPoster(String name)
    {
        for(int i = 0; i < this.posters.size(); i++)
        {
            Image image = this.posters.get(i);
            
            if(image.getFileName().equalsIgnoreCase(name))
            {
                return image;
            }
        }
        
        return null;
    }
    
    
    /**
     * @return The live list of backdrops, never null
     */
    public ArrayList<Image> getBackdrops()
    {
        return backdrops;
    }
    
    /**
     * Finds the best backdrop: the highest rated one whose language is English or has no language. If none
     * qualifies, which includes images that have no votes, the first backdrop is returned.
     *
     * @return The best backdrop
     * @throws IndexOutOfBoundsException If there are no backdrops; check {@link #getBackdrops()} first
     */
    public Image getBackdrop()
    {
        int backdrop = 0;
        double vote = 0;
        
        for(int i = 0; i < this.backdrops.size(); i++)
        {
            Image image = this.backdrops.get(i);
            
            if((image.getISO_639_1().equalsIgnoreCase("en") || image.getISO_639_1().equalsIgnoreCase("")) && image.getVoteAverage() > vote)
            {
                backdrop = i;
                vote = this.backdrops.get(i).getVoteAverage();
            }
        }
        
        return backdrops.get(backdrop);
    }
    
    /**
     * @param name The file name of the backdrop, as returned by {@link Image#getFileName()}. Case is ignored
     * @return The matching backdrop, or null if there is none
     */
    public Image getBackdrop(String name)
    {
        for(int i = 0; i < this.backdrops.size(); i++)
        {
            Image image = this.backdrops.get(i);
            
            if(image.getFileName().equalsIgnoreCase(name))
            {
                return image;
            }
        }
        
        return null;
    }
    
    /**
     * @return The live list of stills, never null
     */
    public ArrayList<Image> getStills()
    {
        return stills;
    }
    
    /**
     * @param name The file name of the still, as returned by {@link Image#getFileName()}. Case is ignored
     * @return The matching still, or null if there is none
     */
    public Image getStill(String name)
    {
        for(int i = 0; i < this.stills.size(); i++)
        {
            Image image = this.stills.get(i);
            
            if(image.getFileName().equalsIgnoreCase(name))
            {
                return image;
            }
        }
        
        return null;
    }
    
    /**
     * Finds the best still: the highest rated one whose language is English or has no language. If none
     * qualifies, which includes images that have no votes, the first still is returned.
     *
     * @return The best still
     * @throws IndexOutOfBoundsException If there are no stills; check {@link #getStills()} first
     */
    public Image getStill()
    {
        int still = 0;
        double vote = 0;
        
        for(int i = 0; i < this.stills.size(); i++)
        {
            Image image = this.stills.get(i);
            
            if((image.getISO_639_1().equalsIgnoreCase("en") || image.getISO_639_1().equalsIgnoreCase("")) && image.getVoteAverage() > vote)
            {
                still = i;
                vote = image.getVoteAverage();
            }
        }
        
        return stills.get(still);
    }
    
    /**
     * Builds the image lists from a response.
     *
     * @param data   The JSON text
     * @param config The TMDB configuration
     * @return The images
     * @throws org.json.JSONException If {@code id} is missing
     */
    public static Images parse(String data, Configuration config)
    {
        return new Images().constructModel(data, config);
    }

    /**
     * Builds the image lists from a saved response.
     *
     * @param data   The file to read
     * @param config The TMDB configuration
     * @return The images
     * @throws IOException If the file cannot be read
     */
    public static Images parse(File data, Configuration config) throws IOException
    {
        return new Images().constructModel(data, config);
    }
    
    /**
     * Reads the {@code backdrops}, {@code posters} and {@code stills} arrays. Entries are added to the lists, so call it once on a new instance.
     */
    @Override
    protected Images constructModel(String data, Configuration config) 
    {
        //Images images = new Images();
        this.raw_json = data;
        this.config = config;
        
        
        JSONObject json = new JSONObject(data);
        
        this.tmdb_id = json.getInt("id");
        
        if(json.has("backdrops"))
        {
            JSONArray bd = json.getJSONArray("backdrops");

            for(int i = 0; i < bd.length(); i++)
            {
                this.backdrops.add(Image.parseString(bd.getJSONObject(i).toString(), ImageType.BACKDROP, config));
            }
        }
        
        if(json.has("posters"))
        {
            JSONArray post = json.getJSONArray("posters");

            for(int i = 0; i < post.length(); i++)
            {
                this.posters.add(Image.parseString(post.getJSONObject(i).toString(), ImageType.POSTER, config));
            }
        }
        
        if(json.has("stills"))
        {
            JSONArray post = json.getJSONArray("stills");

            for(int i = 0; i < post.length(); i++)
            {
                this.stills.add(Image.parseString(post.getJSONObject(i).toString(), ImageType.STILLS, config));
            }
        }
        
        
        return this;
    }
    
}
