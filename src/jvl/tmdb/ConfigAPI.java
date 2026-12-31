
package jvl.tmdb;

import java.io.IOException;
import jvl.tmdb.model.Configuration;

/**
 * Gets the TMDB configuration (image base URLs and sizes). It is fetched once and kept for the life of
 * the process, because it very rarely changes.
 */
public class ConfigAPI 
{
    /*
     * Cache the config.  This should very rarely change.
    */
    private static Configuration config;
    
    /**
     * Gets the configuration, calling TMDB only the first time. A failed call is not remembered, so the
     * next call tries again.
     *
     * @param request  The request object that holds the API key
     * @param blocking If true, wait and retry when TMDB's rate limit is reached. If false, a {@link RateLimitException} is thrown instead
     * @return The configuration, or null if TMDB answered with an error status
     * @throws IOException If the call fails or the response cannot be read
     * @throws RateLimitException If the rate limit was reached and {@code blocking} is false
     */
    public static Configuration getConfig(TMDBRequest request, boolean blocking) throws IOException, RateLimitException
    {
        //TODO: Determing how to handle response data.
        
        // Only call TMDB if the configuration has not been loaded yet
        if(ConfigAPI.config == null)
        {
            TMDBResponse response = request.Execute("configuration", blocking);
            
            // TMDB answered with an error status such as 404. Callers get null
            if(!response.isSuccess())
            {
                System.out.println("getSeasonDetails was unsuccessful status code: " + response.getStatusCode());
                return null;
            }

            config = Configuration.parseString(response.getData());
            
            return ConfigAPI.config;
        }
        else
        {
            return ConfigAPI.config;
        }
    }
}
