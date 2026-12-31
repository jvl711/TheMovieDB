
package jvl.tmdb;


/**
 * Thrown when TMDB rejects the API key (HTTP 401). It is unchecked because retrying cannot succeed
 * until the key is fixed.
 */
public class APIKeyException extends RuntimeException
{
    /**
     * @param errorMessage A description of the problem
     */
    public APIKeyException(String errorMessage) 
    {
        super(errorMessage);
    }
}
