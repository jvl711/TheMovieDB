
package jvl.tmdb;

/**
 * Thrown when TMDB's rate limit was reached (HTTP 429) and the caller asked for a non-blocking call.
 * A blocking call waits for the time TMDB gives and retries instead of throwing this.
 */
public class RateLimitException extends Exception
{
    /**
     * @param errorMessage A description of the problem
     */
    public RateLimitException(String errorMessage) 
    {
        super(errorMessage);
    }
}
