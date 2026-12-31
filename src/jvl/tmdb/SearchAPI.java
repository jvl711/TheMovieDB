
package jvl.tmdb;

import java.io.IOException;
import java.util.HashMap;
import jvl.tmdb.model.SearchResultType;
import jvl.tmdb.model.SearchResults;


/**
 * Searches TMDB for movies and shows. Only the first page of results is requested. Every method
 * returns null when TMDB answers with an error status.
 */
public class SearchAPI 
{

    /**
     * Searches for movies by title.
     *
     * @param request  The request object that holds the API key
     * @param query    The title to search for
     * @param blocking If true, wait and retry when TMDB's rate limit is reached. If false, a {@link RateLimitException} is thrown instead
     * @return The first page of results, or null if TMDB answered with an error status
     * @throws IOException If the call fails or the response cannot be read
     * @throws RateLimitException If the rate limit was reached and {@code blocking} is false
     */
    public static SearchResults searchMovies(TMDBRequest request, String query, boolean blocking) throws IOException, RateLimitException
    {
        HashMap<String, String> params = new HashMap();
        
        // TMDB wants the search text as a query parameter. TMDBRequest URL encodes it
        params.put("query", query);
        // Only the first page of results is used
        params.put("page", "1");
        
        TMDBResponse response = request.Execute("search", "movie", params, blocking);
        
        // TMDB answered with an error status such as 404. Callers get null
        if(!response.isSuccess())
        {
            System.out.println("getSeasonDetails was unsuccessful status code: " + response.getStatusCode());
            return null;
        }
        
        return SearchResults.parseString(response.getData(), SearchResultType.MOVIE, query);
    }
    
    /**
     * Searches for movies by title and release year.
     *
     * @param request  The request object that holds the API key
     * @param query    The title to search for
     * @param year     The release year to narrow the search to
     * @param blocking If true, wait and retry when TMDB's rate limit is reached. If false, a {@link RateLimitException} is thrown instead
     * @return The first page of results, or null if TMDB answered with an error status
     * @throws IOException If the call fails or the response cannot be read
     * @throws RateLimitException If the rate limit was reached and {@code blocking} is false
     */
    public static SearchResults searchMovies(TMDBRequest request, String query, int year, boolean blocking) throws IOException, RateLimitException
    {
        HashMap<String, String> params = new HashMap();
        
        // TMDB wants the search text as a query parameter. TMDBRequest URL encodes it
        params.put("query", query);
        // Only the first page of results is used
        params.put("page", "1");
        params.put("year", year + "");
        
        TMDBResponse response = request.Execute("search", "movie", params, blocking);
        
        // TMDB answered with an error status such as 404. Callers get null
        if(!response.isSuccess())
        {
            System.out.println("getSeasonDetails was unsuccessful status code: " + response.getStatusCode());
            return null;
        }
        
        return SearchResults.parseString(response.getData(), SearchResultType.MOVIE, query);
    }
    
    /**
     * Searches for TV shows by title. A show whose name matches the query exactly (ignoring case) is
     * placed first in the results.
     *
     * @param request  The request object that holds the API key
     * @param query    The title to search for
     * @param blocking If true, wait and retry when TMDB's rate limit is reached. If false, a {@link RateLimitException} is thrown instead
     * @return The first page of results, or null if TMDB answered with an error status
     * @throws IOException If the call fails or the response cannot be read
     * @throws RateLimitException If the rate limit was reached and {@code blocking} is false
     */
    public static SearchResults searchTV(TMDBRequest request, String query, boolean blocking) throws IOException, RateLimitException
    {
        HashMap<String, String> params = new HashMap();
        
        // TMDB wants the search text as a query parameter. TMDBRequest URL encodes it
        params.put("query", query);
        // Only the first page of results is used
        params.put("page", "1");
        
        TMDBResponse response = request.Execute("search", "tv", params, blocking);
        
        // TMDB answered with an error status such as 404. Callers get null
        if(!response.isSuccess())
        {
            System.out.println("getSeasonDetails was unsuccessful status code: " + response.getStatusCode());
            return null;
        }
        
        return SearchResults.parseString(response.getData(), SearchResultType.SHOWS, query);
    }
    
}
