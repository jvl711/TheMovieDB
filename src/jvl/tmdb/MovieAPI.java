
package jvl.tmdb;

import java.util.logging.Logger;
import java.io.IOException;
import java.util.logging.Level;
import jvl.tmdb.model.Credits;
import jvl.tmdb.model.Images;
import jvl.tmdb.model.Movie;
import jvl.tmdb.model.MovieReleases;


/**
 * Calls to the TMDB {@code movie} endpoints. Every method returns null when TMDB answers with an error
 * status (for example 404 for an unknown ID), so callers must check for null.
 */
public class MovieAPI 
{
    private static final Logger LOG = Logger.getLogger(MovieAPI.class.getName());
    
    
    /**
     * Gets the details of a movie ({@code movie/{id}}).
     *
     * @param request The request object that holds the API key
     * @param id TMDB movie ID
     * @param blocking If true, wait and retry when TMDB's rate limit is reached. If false, a {@link RateLimitException} is thrown instead
     * @return The movie, or null if TMDB answered with an error status such as 404
     * @throws IOException If the call fails or the response cannot be read
     * @throws RateLimitException If the rate limit was reached and {@code blocking} is false
     * @throws APIKeyException If TMDB rejects the API key
     */
    public static Movie getDetails(TMDBRequest request, int id, boolean blocking) throws IOException, RateLimitException
    {
        LOG.info("Making webservice call");

        //TODO: Determing how to handle response data.
        TMDBResponse response = request.Execute("movie", id, blocking);

        // TMDB answered with an error status such as 404. Callers get null
        if(!response.isSuccess())
        {
            LOG.log(Level.WARNING, "unsuccessful status code: {0}", response.getStatusCode());
            return null;
        }
        
        // The configuration (cached) is passed to the model so it can build image URLs
        return Movie.parse(response.getData(), ConfigAPI.getConfig(request, blocking));
    }
    
    /**
     * Gets the posters and backdrops of a movie ({@code movie/{id}/images}).
     *
     * @param request The request object that holds the API key
     * @param id TMDB movie ID
     * @param blocking If true, wait and retry when TMDB's rate limit is reached. If false, a {@link RateLimitException} is thrown instead
     * @return The images, or null if TMDB answered with an error status such as 404
     * @throws IOException If the call fails or the response cannot be read
     * @throws RateLimitException If the rate limit was reached and {@code blocking} is false
     * @throws APIKeyException If TMDB rejects the API key
     */
    public static Images getImages(TMDBRequest request, int id, boolean blocking) throws IOException, RateLimitException
    {
        LOG.info("Making webservice call");
        
        TMDBResponse response = request.Execute("movie", id, "images", blocking);
        
        // TMDB answered with an error status such as 404. Callers get null
        if(!response.isSuccess())
        {
            LOG.log(Level.WARNING, "unsuccessful status code: {0}", response.getStatusCode());
            return null;
        }
        
        // The configuration (cached) is passed to the model so it can build image URLs
        return Images.parse(response.getData(), ConfigAPI.getConfig(request, blocking));
    }
    
    /**
     * Gets the cast and crew of a movie ({@code movie/{id}/credits}).
     *
     * @param request The request object that holds the API key
     * @param id TMDB movie ID
     * @param blocking If true, wait and retry when TMDB's rate limit is reached. If false, a {@link RateLimitException} is thrown instead
     * @return The credits, or null if TMDB answered with an error status such as 404
     * @throws IOException If the call fails or the response cannot be read
     * @throws RateLimitException If the rate limit was reached and {@code blocking} is false
     * @throws APIKeyException If TMDB rejects the API key
     */
    public static Credits getCredits(TMDBRequest request, int id, boolean blocking) throws IOException, RateLimitException
    {
        LOG.info("Making webservice call");
        TMDBResponse response = request.Execute("movie", id, "credits", blocking);
        
        // TMDB answered with an error status such as 404. Callers get null
        if(!response.isSuccess())
        {
            LOG.log(Level.WARNING, "unsuccessful status code: {0}", response.getStatusCode());
            return null;
        }
        
        // The configuration (cached) is passed to the model so it can build image URLs
        return Credits.parse(response.getData(), ConfigAPI.getConfig(request, blocking));
    }
    
    /**
     * Gets the release dates and certifications of a movie in every country ({@code movie/{id}/release_dates}).
     *
     * @param request The request object that holds the API key
     * @param id TMDB movie ID
     * @param blocking If true, wait and retry when TMDB's rate limit is reached. If false, a {@link RateLimitException} is thrown instead
     * @return The releases, or null if TMDB answered with an error status such as 404
     * @throws IOException If the call fails or the response cannot be read
     * @throws RateLimitException If the rate limit was reached and {@code blocking} is false
     * @throws APIKeyException If TMDB rejects the API key
     */
    public static MovieReleases getReleases(TMDBRequest request, int id, boolean blocking) throws IOException, RateLimitException
    {
        LOG.info("Making webservice call");
        TMDBResponse response = request.Execute("movie", id, "release_dates", blocking);
        
        // TMDB answered with an error status such as 404. Callers get null
        if(!response.isSuccess())
        {
            LOG.log(Level.WARNING, "unsuccessful status code: {0}", response.getStatusCode());
            return null;
        }
        
        // The configuration (cached) is passed to the model so it can build image URLs
        return MovieReleases.parse(response.getData(), ConfigAPI.getConfig(request, blocking));
    }
}
