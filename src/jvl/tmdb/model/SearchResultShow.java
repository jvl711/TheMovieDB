
package jvl.tmdb.model;

import org.json.JSONObject;


/**
 * One TV show from a show search. It has only the basic fields; use the show details call for the
 * rest.
 */
public class SearchResultShow 
{
    private String poster_path;
    private double popularity;
    private int tmdb_id;
    private String backdrop_path;
    private double vote_average;
    private String overview;
    private String first_air_date;
    private String original_language;
    private int vote_count;
    private String name;
    private String original_name;
    
    /**
     * @return The show title
     */
    public String getName()
    {
        return this.name;
    }
    
    /**
     * @return The show summary, or an empty string if there is none
     */
    public String getOverview()
    {
        return this.overview;
    }
            
    /**
     * @return The TMDB show ID
     */
    public int getTmdbID() 
    {
        return tmdb_id;
    }
    
    /**
     * Builds a result from one entry of the {@code results} array. Popularity and vote average are
     * {@code NaN} when missing.
     *
     * @param data The JSON text of the entry
     * @return The result
     * @throws org.json.JSONException If {@code id}, {@code name} or {@code original_name} is missing
     */
    public static SearchResultShow parseString(String data)
    {
        SearchResultShow resultShow = new SearchResultShow();
        
        JSONObject json = new JSONObject(data);
        
        resultShow.poster_path = json.optString("poster_path", "");
        resultShow.popularity = json.optDouble("popularity");
        resultShow.tmdb_id = json.getInt("id");
        resultShow.backdrop_path = json.optString("backdrop_path", "");
        resultShow.vote_average = json.optDouble("vote_average");
        resultShow.overview = json.optString("overview");
        resultShow.first_air_date = json.optString("first_air_date");
        
        //origin_country
        //genre_ids
        resultShow.original_language = json.optString("original_language");
        resultShow.vote_count = json.optInt("vote_count");
        resultShow.name = json.getString("name");
        resultShow.original_name = json.getString("original_name");

        return resultShow;
    }
    
}
