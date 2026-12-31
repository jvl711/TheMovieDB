
package jvl.tmdb.model;

import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;


/**
 * One page of search results, holding either movies or shows depending on the type that was searched.
 */
public class SearchResults 
{
    private int page;
    private int total_pages;
    private int total_results;
    private String searchQuery;
    private ArrayList<SearchResultMovie> movies;
    private ArrayList<SearchResultShow> shows;
    
    
    /**
     * Creates an empty result page.
     *
     * @param searchQuery The text that was searched for
     */
    public SearchResults(String searchQuery)
    {
        movies = new ArrayList<SearchResultMovie>();
        shows = new ArrayList<SearchResultShow>();
        this.searchQuery = searchQuery;
    }
    
    /**
     * @return The page number of this result, starting at 1
     */
    public int getPage()
    {
        return page;
    }
    
    /**
     * @return The total number of pages for the search
     */
    public int getTotalPages()
    {
        return total_pages;
    }
    
    /**
     * @return The total number of results across all pages
     */
    public int getTotalResults()
    {
        return total_results;
    }
    
    /**
     * @return The live list of movie results. Empty for a show search
     */
    public ArrayList<SearchResultMovie> getMovies()
    {
        return movies;
    }
    
    /**
     * @return The live list of show results. Empty for a movie search. A show whose name matches the query exactly (ignoring case) is moved to the front
     */
    public ArrayList<SearchResultShow> getShows()
    {
        return shows;
    }
    
    /**
     * Builds a page of results from a search response.
     *
     * @param data        The JSON text of the response
     * @param type        Whether the response holds movies or shows
     * @param searchQuery The text that was searched for, used to move an exact name match to the front of the shows
     * @return The result page
     * @throws org.json.JSONException If {@code page}, {@code total_pages}, {@code total_results} or {@code results} is missing
     */
    public static SearchResults parseString(String data, SearchResultType type, String searchQuery)
    {
        SearchResults results = new SearchResults(searchQuery);
        
        JSONObject json = new JSONObject(data);
        
        results.page = json.getInt("page");
        results.total_pages = json.getInt("total_pages");
        results.total_results = json.getInt("total_results");
        
        JSONArray resultArray = json.getJSONArray("results");
        
        if(type == SearchResultType.MOVIE)
        {
            for(int i = 0; i < resultArray.length(); i++)
            {
                results.movies.add(SearchResultMovie.parseString(resultArray.get(i).toString()));
            }
        }
        else if(type == SearchResultType.SHOWS)
        {
            for(int i = 0; i < resultArray.length(); i++)
            {
                results.shows.add(SearchResultShow.parseString(resultArray.get(i).toString()));
            }
            
            //look to see if there is an eact match for the query string.  If so move it to the top of the list
            for(int i = 0; i < results.shows.size(); i++)
            {
                if(results.shows.get(i).getName().equalsIgnoreCase(searchQuery))
                {
                    SearchResultShow show = results.shows.remove(i);
                    results.shows.add(0, show);
                    break;
                }
            }
        }
        
        return results;
    }
    
}
