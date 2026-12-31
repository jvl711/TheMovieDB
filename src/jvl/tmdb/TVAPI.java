
package jvl.tmdb;

import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;
import jvl.tmdb.model.Credits;
import jvl.tmdb.model.Images;
import jvl.tmdb.model.Season;
import jvl.tmdb.model.ShowContentRatings;
import jvl.tmdb.model.TV;


/**
 * Calls to the TMDB {@code tv} endpoints. Every method returns null when TMDB answers with an error
 * status (for example 404 for an unknown ID), so callers must check for null.
 */
public class TVAPI 
{
    private static final Logger LOG = Logger.getLogger(TVAPI.class.getName());
    
    /**
     * Gets the details of a show ({@code tv/{id}}).
     *
     * @param request The request object that holds the API key
     * @param id TMDB show ID
     * @param blocking If true, wait and retry when TMDB's rate limit is reached. If false, a {@link RateLimitException} is thrown instead
     * @return The show, or null if TMDB answered with an error status such as 404
     * @throws IOException If the call fails or the response cannot be read
     * @throws RateLimitException If the rate limit was reached and {@code blocking} is false
     * @throws APIKeyException If TMDB rejects the API key
     */
    public static TV getDetails(TMDBRequest request, int id, boolean blocking) throws IOException, RateLimitException
    {
        LOG.info("Making webservice call");
        
        TMDBResponse response = request.Execute("tv", id, blocking);
        
        // TMDB answered with an error status such as 404. Callers get null
        if(!response.isSuccess())
        {
            LOG.log(Level.WARNING, "unsuccessful status code: {0}", response.getStatusCode());
            return null;
        }
        
        // The configuration (cached) is passed to the model so it can build image URLs
        return TV.parse(response.getData(), ConfigAPI.getConfig(request, blocking));
    }
    
    /**
     * Gets the content ratings (parental ratings) of a show for every country ({@code tv/{id}/content_ratings}).
     *
     * @param request The request object that holds the API key
     * @param id TMDB show ID
     * @param blocking If true, wait and retry when TMDB's rate limit is reached. If false, a {@link RateLimitException} is thrown instead
     * @return The content ratings, or null if TMDB answered with an error status such as 404
     * @throws IOException If the call fails or the response cannot be read
     * @throws RateLimitException If the rate limit was reached and {@code blocking} is false
     * @throws APIKeyException If TMDB rejects the API key
     */
    public static ShowContentRatings getShowContentRatings(TMDBRequest request, int id, boolean blocking) throws IOException, RateLimitException
    {
        LOG.info("Making webservice call");
        TMDBResponse response = request.Execute("tv", id, "content_ratings", blocking);
        
        // TMDB answered with an error status such as 404. Callers get null
        if(!response.isSuccess())
        {
            LOG.log(Level.WARNING, "unsuccessful status code: {0}", response.getStatusCode());
            return null;
        }
        // The configuration (cached) is passed to the model so it can build image URLs
        return ShowContentRatings.parse(response.getData(), ConfigAPI.getConfig(request, blocking));
    }

    /**
     * Gets the posters and backdrops of a show ({@code tv/{id}/images}).
     *
     * @param request The request object that holds the API key
     * @param id TMDB show ID
     * @param blocking If true, wait and retry when TMDB's rate limit is reached. If false, a {@link RateLimitException} is thrown instead
     * @return The images, or null if TMDB answered with an error status such as 404
     * @throws IOException If the call fails or the response cannot be read
     * @throws RateLimitException If the rate limit was reached and {@code blocking} is false
     * @throws APIKeyException If TMDB rejects the API key
     */
    public static Images getImages(TMDBRequest request, int id, boolean blocking) throws IOException, RateLimitException
    {
        LOG.info("Making webservice call");
        TMDBResponse response = request.Execute("tv", id, "images", blocking);
        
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
     * Gets the cast and crew of a show ({@code tv/{id}/credits}).
     *
     * @param request The request object that holds the API key
     * @param id TMDB show ID
     * @param blocking If true, wait and retry when TMDB's rate limit is reached. If false, a {@link RateLimitException} is thrown instead
     * @return The credits, or null if TMDB answered with an error status such as 404
     * @throws IOException If the call fails or the response cannot be read
     * @throws RateLimitException If the rate limit was reached and {@code blocking} is false
     * @throws APIKeyException If TMDB rejects the API key
     */
    public static Credits getCredits(TMDBRequest request, int id, boolean blocking) throws IOException, RateLimitException
    {
        LOG.info("Making webservice call");
        TMDBResponse response = request.Execute("tv", id, "credits", blocking);
        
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
     * Gets a season of a show, including its episodes ({@code tv/{id}/season/{n}}).
     *
     * @param request The request object that holds the API key
     * @param showId       TMDB show ID
     * @param seasonNumber The season number, 0 for specials
     * @param blocking If true, wait and retry when TMDB's rate limit is reached. If false, a {@link RateLimitException} is thrown instead
     * @return The season, or null if TMDB answered with an error status such as 404
     * @throws IOException If the call fails or the response cannot be read
     * @throws RateLimitException If the rate limit was reached and {@code blocking} is false
     * @throws APIKeyException If TMDB rejects the API key
     */
    public static Season getSeasonDetails(TMDBRequest request, int showId, int seasonNumber, boolean blocking) throws IOException, RateLimitException
    {
        LOG.info("Making webservice call");
        TMDBResponse response = request.Execute("tv", showId, "season", seasonNumber, blocking);
        
        // TMDB answered with an error status such as 404. Callers get null
        if(!response.isSuccess())
        {
            LOG.log(Level.WARNING, "unsuccessful status code: {0}", response.getStatusCode());
            return null;
        }

        // The configuration (cached) is passed to the model so it can build image URLs
        return Season.parse(response.getData(), ConfigAPI.getConfig(request, blocking));
        
    }
    
    /**
     * Gets the posters of a season ({@code tv/{id}/season/{n}/images}).
     *
     * @param request The request object that holds the API key
     * @param showId       TMDB show ID
     * @param seasonNumber The season number, 0 for specials
     * @param blocking If true, wait and retry when TMDB's rate limit is reached. If false, a {@link RateLimitException} is thrown instead
     * @return The images, or null if TMDB answered with an error status such as 404
     * @throws IOException If the call fails or the response cannot be read
     * @throws RateLimitException If the rate limit was reached and {@code blocking} is false
     * @throws APIKeyException If TMDB rejects the API key
     */
    public static Images getSeasonImages(TMDBRequest request, int showId, int seasonNumber, boolean blocking) throws IOException, RateLimitException
    {
        LOG.info("Making webservice call");
        TMDBResponse response = request.Execute("tv", showId, "season", seasonNumber, "images", blocking);
        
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
     * Gets the stills of an episode ({@code tv/{id}/season/{n}/episode/{e}/images}).
     *
     * @param request The request object that holds the API key
     * @param showId        TMDB show ID
     * @param seasonNumber  The season number, 0 for specials
     * @param episodeNumber The episode number within the season
     * @param blocking If true, wait and retry when TMDB's rate limit is reached. If false, a {@link RateLimitException} is thrown instead
     * @return The images, or null if TMDB answered with an error status such as 404
     * @throws IOException If the call fails or the response cannot be read
     * @throws RateLimitException If the rate limit was reached and {@code blocking} is false
     * @throws APIKeyException If TMDB rejects the API key
     */
    public static Images getEpisodeImages(TMDBRequest request, int showId, int seasonNumber, int episodeNumber, boolean blocking) throws IOException, RateLimitException
    {
        LOG.info("Making webservice call");
        TMDBResponse response = request.Execute("tv", showId, "season", seasonNumber, "episode", episodeNumber, "images", blocking);
        
        // TMDB answered with an error status such as 404. Callers get null
        if(!response.isSuccess())
        {
            LOG.log(Level.WARNING, "unsuccessful status code: {0}", response.getStatusCode());
            return null;
        }
        
        // The configuration (cached) is passed to the model so it can build image URLs
        return Images.parse(response.getData(), ConfigAPI.getConfig(request, blocking));
    }
    
    
}
