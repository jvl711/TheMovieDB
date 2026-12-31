package jvl.tmdb;

/**
 * The result of one call to TMDB: the HTTP status, the body and the rate limit information TMDB
 * sent with it.
 */
public class TMDBResponse 
{
    /**
     * Name of the response header with the number of requests allowed in the rate limit window.
     */
    public static final String RATE_LIMIT_KEY = "X-RateLimit-Limit";
    /**
     * Name of the response header with the number of requests left in the window.
     */
    public static final String RATE_LIMIT_REMAINING_KEY = "X-RateLimit-Remaining";
    /**
     * Name of the response header with the time the window resets.
     */
    public static final String RATE_LIMIT_RESET_KEY = "X-RateLimit-Reset";
    /**
     * Name of the response header with the seconds to wait after a 429 response.
     */
    public static final String RETRY_AFTER = "Retry-After";
    
    private int rateLimit;
    private int rateRemaining;
    private long rateReset;
    private int statusCode;
    private boolean isSuccess;
    private String data;
    
    /**
     * Creates a response that has no body, used for error statuses. The rate limit values are 0.
     *
     * @param statusCode The HTTP status code
     * @param isSuccess  Whether the call succeeded
     */
    public TMDBResponse(int statusCode, boolean isSuccess)
    {
        this.statusCode = statusCode;
        this.isSuccess = isSuccess;
        this.rateLimit = 0;
        this.rateRemaining = 0;
        this.rateReset = 0;
    }
    
    /**
     * Creates a successful response. The rate limit headers are optional: a missing or non-numeric
     * value leaves that number at 0.
     *
     * @param responseCode  The HTTP status code
     * @param data          The response body, normally JSON
     * @param rateLimit     The value of the {@link #RATE_LIMIT_KEY} header, or null
     * @param rateRemaining The value of the {@link #RATE_LIMIT_REMAINING_KEY} header, or null
     * @param rateReset     The value of the {@link #RATE_LIMIT_RESET_KEY} header, or null
     */
    public TMDBResponse(int responseCode, String data, String rateLimit, String rateRemaining, String rateReset)
    {
        this.statusCode = responseCode;
        this.data = data;
        this.isSuccess = true;
        
        // The rate limit headers are optional. A missing or invalid value is ignored and the number stays 0
        if(rateLimit != null)
        {
            try
            {
                this.rateLimit = Integer.parseInt(rateLimit);
            }
            catch(Exception ex) {}
        }
        
        if(rateRemaining != null)
        {
            try
            {
                this.rateRemaining = Integer.parseInt(rateRemaining);
            }
            catch(Exception ex) {}
        }
        
        if(rateReset != null)
        {
            try
            {
                this.rateReset = Long.parseLong(rateReset);
            }
            catch(Exception ex) {}
        }
    }
    
    /**
     * @return The number of requests allowed in the rate limit window, or 0 if TMDB did not say
     */
    public int getRateLimit()
    {
        return this.rateLimit;
    }
    
    /**
     * @return The number of requests left in the window, or 0 if TMDB did not say
     */
    public int getRateRemaining()
    {
        return this.rateRemaining;
    }
    
    /**
     * @return The HTTP status code
     */
    public int getStatusCode()
    {
        return this.statusCode;
    }
    
    /**
     * @return True if TMDB answered with a status below 400
     */
    public boolean isSuccess()
    {
        return this.isSuccess;
    }
    
    /**
     * @return The response body, or null for an unsuccessful response
     */
    public String getData()
    {
        return data;
    }
    
}
