package jvl.tmdb.model;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.HashMap;
import jvl.tmdb.AbstractTMDBModel;
import org.json.JSONArray;
import org.json.JSONObject;

/**
 * The details of a movie, from the {@code movie/{id}} call. Release certifications are separate, see
 * {@link MovieReleases}.
 */
public class Movie extends AbstractTMDBModel<Movie>
{
    private boolean adult;
    private String backdrop;
    private long budget;
    private HashMap<Integer, String> genres;
    private String homepage;
    private String imdb_id;
    private int collection_id;
    private boolean in_collection;
    //"original_language":"en"
    private String original_title;
    private String overview;
    private double popularity;
    private String poster_path;
    //"production_companies"
    //"production_countries"
    private String release_date; //YYYY-MM-DD
    private long revenue;
    private int runtime;
    //"spoken_languages"
    private String status; //Rumored, Planned, In Production, Post Production, Released, Canceled
    private String tagline;
    private String title;
    private boolean video;
    private double vote_average;
    private int vote_count;
    
    /**
     * @return True if TMDB marks the movie as adult content
     */
    public boolean isAdult() 
    {
        return adult;
    }

    /**
     * @return The budget in US dollars, 0 if unknown
     */
    public long getBudget() 
    {
        return budget;
    }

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
     * @return The official web site, or an empty string if there is none
     */
    public String getHomepage() 
    {
        return homepage;
    }

    /**
     * @return The IMDb ID, for example {@code tt0133093}, or an empty string if there is none
     */
    public String getImdbID() 
    {
        return imdb_id;
    }

    /**
     * @return The title in the original language
     */
    public String getOriginalTitle() 
    {
        return original_title;
    }

    /**
     * @return The movie summary. May be empty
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
     * @return The secure URL of the poster at original size. Ends after {@code original} if the movie has no poster
     */
    public String getPosterURL() 
    {
        
        return config.getSecureImageBaseURL() + "original" + poster_path;
    }
    
    /**
     * @return The secure URL of the backdrop at original size. Ends after {@code original} if the movie has no backdrop
     */
    public String getBackdropURL() 
    {
        return config.getSecureImageBaseURL() + "original" + backdrop;
    }

    /**
     * The date the movie was released
     * 
     * @return Date in the format YYYY-MM-DD or empty string
     */
    public String getReleaseDate() 
    {
        return release_date;
    }
    
    /**
     * Returns the year if a release date exists, or an empty string otherwise
     * @return The year in the format YYYY or empty string
     */
    public String getReleaseYear()
    {
        if(this.release_date.length() > 0)
        {
            return this.release_date.split("-")[0];
        }
        
        return "";
    }

    /**
     * @return The revenue in US dollars, 0 if unknown
     */
    public long getRevenue() 
    {
        return revenue;
    }

    /**
     * @return The runtime in minutes, 0 if unknown
     */
    public int getRuntime() 
    {
        return runtime;
    }

    /**
     * @return The release status: Rumored, Planned, In Production, Post Production, Released or Canceled
     */
    public String getStatus() 
    {
        return status;
    }

    /**
     * @return The tagline, or an empty string if there is none
     */
    public String getTagline() 
    {
        return tagline;
    }

    /**
     * @return The title
     */
    public String getTitle() 
    {
        return title;
    }

    /**
     * @return True if TMDB marks the entry as a video rather than a theatrical movie
     */
    public boolean isVideo() 
    {
        return video;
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
     * @return The TMDB ID of the collection the movie belongs to. Only meaningful if {@link #isInCollection()} is true
     */
    public int getCollectionID()
    {
        return this.collection_id;
    }
    
    /**
     * @return True if the movie belongs to a collection, such as a film series
     */
    public boolean isInCollection()
    {
        return this.in_collection;
    }
    
    /**
     * Reads the fields of the movie. The required keys are listed on {@link #parse(String, Configuration)}.
     */
    @Override
    protected Movie constructModel(String data, Configuration config) 
    {
        this.config = config;
        JSONObject json = new JSONObject(data);
        
        this.raw_json = data;
        this.adult = json.getBoolean("adult");
        this.backdrop = json.optString("backdrop_path", "");   
        this.budget = json.getLong("budget");
    
        this.genres = new HashMap();        
        JSONArray temp_genres = json.getJSONArray("genres");
        
        for(int i = 0; i < temp_genres.length(); i++)
        {
            this.genres.put(temp_genres.getJSONObject(i).getInt("id"), temp_genres.getJSONObject(i).getString("name"));
        }
        
        this.homepage = json.optString("homepage", "");
        this.tmdb_id = json.getInt("id");
        this.imdb_id = json.optString("imdb_id", "");
        this.original_title = json.getString("original_title");
        this.overview = json.optString("overview", "");
        this.popularity = json.getDouble("popularity");
        this.poster_path = json.optString("poster_path", "");
        this.release_date = json.getString("release_date");
        this.revenue = json.getLong("revenue");
        this.runtime = json.optInt("runtime");
        this.status = json.getString("status");
        this.tagline = json.optString("tagline", "");
        this.title = json.getString("title");
        this.video = json.getBoolean("video");
        this.vote_average = json.getDouble("vote_average");
        this.vote_count = json.getInt("vote_count");
        
        if(!json.isNull("belongs_to_collection"))
        {
            this.collection_id = json.getJSONObject("belongs_to_collection").getInt("id");
            this.in_collection = true;
        }
        else
        {
            this.in_collection = false;
        }
        
        return this;
    }
    
    /**
     * Builds a movie from the response of the movie details call.
     *
     * @param data   The JSON text
     * @param config The TMDB configuration
     * @return The movie
     * @throws org.json.JSONException If {@code adult}, {@code budget}, {@code genres}, {@code id}, {@code original_title}, {@code popularity}, {@code release_date}, {@code revenue}, {@code status}, {@code title}, {@code video}, {@code vote_average} or {@code vote_count} is missing
     */
    public static Movie parse(String data, Configuration config) 
    {
        return new Movie().constructModel(data, config);
    }

    /**
     * Builds a movie from a saved response.
     *
     * @param data   The file to read
     * @param config The TMDB configuration
     * @return The movie
     * @throws FileNotFoundException If the file does not exist
     * @throws IOException If the file cannot be read
     */
    public static Movie parse(File data, Configuration config) throws FileNotFoundException, IOException
    {
        return new Movie().constructModel(data, config);
    }

    
}
