
package jvl.tmdb.model;

import org.json.JSONObject;


/**
 * One movie from a movie search. It has only the basic fields; use the movie details call for the
 * rest.
 */
public class SearchResultMovie 
{

    //private String poster_path;
    private boolean adult;
    private String overview;
    private String release_date;
    //genre_ids array[integer]
    private int tmdb_id;
    private String original_title;
    private String original_language;
    private String title;
    //private String backdrop_path;
    private double popularity;
    private int vote_count;
    private boolean video;
    private double vote_average;

    
    /**
     * @return The release date as {@code YYYY-MM-DD}, or an empty string if unknown
     */
    public String getReleaseDate()
    {
        return release_date;
    }
    
    /**
     * @return The movie summary
     */
    public String getOverview()
    {
        return overview;
    }
    
    /**
     * @return True if TMDB marks the movie as adult content
     */
    public boolean isAdult()
    {
        return adult;
    }
    
    /**
     * @return The title
     */
    public String getTitle()
    {
        return title;
    }
    
    /**
     * @return The TMDB movie ID
     */
    public int getTmdbID() 
    {
        return tmdb_id;
    }
    
    /**
     * Builds a result from one entry of the {@code results} array.
     *
     * @param data The JSON text of the entry
     * @return The result
     * @throws org.json.JSONException If {@code adult}, {@code overview}, {@code id}, {@code original_title}, {@code original_language}, {@code title}, {@code popularity}, {@code vote_count}, {@code video} or {@code vote_average} is missing
     */
    public static SearchResultMovie parseString(String data)
    {
        SearchResultMovie resultMovie = new SearchResultMovie();
        
        JSONObject json = new JSONObject(data);
        
        //resultMovie.poster_path = json.optString("poster_path", "");
        resultMovie.adult = json.getBoolean("adult");
        resultMovie.overview = json.getString("overview");
        resultMovie.release_date = json.optString("release_date");
        resultMovie.tmdb_id = json.getInt("id");
        resultMovie.original_title = json.getString("original_title");
        resultMovie.original_language = json.getString("original_language");
        resultMovie.title = json.getString("title");
        //resultMovie.backdrop_path = json.optString("backdrop_path", "");
        resultMovie.popularity = json.getDouble("popularity");
        resultMovie.vote_count = json.getInt("vote_count");
        resultMovie.video = json.getBoolean("video");
        resultMovie.vote_average = json.getDouble("vote_average");

        return resultMovie;
    }
    
}
