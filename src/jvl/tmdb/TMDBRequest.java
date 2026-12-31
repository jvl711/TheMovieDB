
package jvl.tmdb;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Makes calls to the TMDB v3 web API with an API key. The {@code Execute} methods build the URL from
 * its parts and return the result as a {@link TMDBResponse}.
 *
 * <p>The URL has the form
 * {@code section[/id][/secondarySection/secondaryId][/tertiarySection/tertiaryId][/command]?api_key=...}.
 * An {@code id} of -1 or a null or empty section or command means that part is left out.</p>
 */
public class TMDBRequest 
{

    /**
     * The root of every TMDB v3 call.
     */
    private static final String BASE_URL = "https://api.themoviedb.org/3/";
    /**
     * How long to wait for a connection, in milliseconds. There is no read timeout.
     */
    private static final int CONNECT_TIMEOUT = 6000;
    private String apiKey;
    private static final Logger LOG = Logger.getLogger(TMDBRequest.class.getName());
      
    /*
    public TMDBRequest()
    {
        LOG.log(Level.FINE, "Setting https.protocols: {0}", "TLSv1,TLSv1.1,TLSv1.2");
        System.setProperty("https.protocols", "TLSv1,TLSv1.1,TLSv1.2");
        this.apiKey = TMDBRequest.DEFAULT_API_KEY;
    }
*/
    
    
    /**
     * Creates a request object.
     *
     * @param apiKey The TMDB v3 API key
     */
    public TMDBRequest(String apiKey)
    {
        //LOG.log(Level.FINE, "Setting https.protocols: {0}", "TLSv1,TLSv1.1,TLSv1.2");
        //System.setProperty("https.protocols", "TLSv1,TLSv1.1,TLSv1.2");
        this.apiKey = apiKey;
    }

    /**
     * @return The API key that is sent with every call
     */
    public String GetAPIKey()
    {
        return this.apiKey;
    }
    
    /**
     * @param apiKey The TMDB v3 API key to send with every call from now on
     */
    public void SetAPIKey(String apiKey)
    {
        this.apiKey = apiKey;
    }
    
    /**
     * Calls {@code section}, for example {@code configuration}.
     *
     * @param section  The first part of the path, for example {@code movie}, {@code tv} or {@code search}
     * @param blocking If true, wait and retry when TMDB's rate limit is reached. If false, a {@link RateLimitException} is thrown instead
     * @return The response. For an error status other than 401 and 429 this is an unsuccessful response with no data
     * @throws MalformedURLException If the URL is invalid
     * @throws IOException If the call fails or the response cannot be read
     * @throws RateLimitException If the rate limit was reached and {@code blocking} is false
     * @throws APIKeyException If TMDB rejects the API key
     */
    public TMDBResponse Execute(String section, boolean blocking) throws MalformedURLException, IOException, RateLimitException
    {
        
        return Execute(section, -1, null, null, blocking);
    }
    
    /**
     * Calls {@code section/command}.
     *
     * @param section  The first part of the path, for example {@code movie}, {@code tv} or {@code search}
     * @param command  The last part of the path
     * @param blocking If true, wait and retry when TMDB's rate limit is reached. If false, a {@link RateLimitException} is thrown instead
     * @return The response. For an error status other than 401 and 429 this is an unsuccessful response with no data
     * @throws MalformedURLException If the URL is invalid
     * @throws IOException If the call fails or the response cannot be read
     * @throws RateLimitException If the rate limit was reached and {@code blocking} is false
     * @throws APIKeyException If TMDB rejects the API key
     */
    public TMDBResponse Execute(String section, String command, boolean blocking) throws MalformedURLException, IOException, RateLimitException
    {
        
        
        return Execute(section, -1, command , null, blocking);
    }
    
    /**
     * Calls {@code section/command} with query parameters, for example {@code search/movie?query=...}.
     *
     * @param section  The first part of the path, for example {@code movie}, {@code tv} or {@code search}
     * @param command     The last part of the path
     * @param QueryParams Query parameters to add, or null. The values are URL encoded
     * @param blocking If true, wait and retry when TMDB's rate limit is reached. If false, a {@link RateLimitException} is thrown instead
     * @return The response. For an error status other than 401 and 429 this is an unsuccessful response with no data
     * @throws MalformedURLException If the URL is invalid
     * @throws IOException If the call fails or the response cannot be read
     * @throws RateLimitException If the rate limit was reached and {@code blocking} is false
     * @throws APIKeyException If TMDB rejects the API key
     */
    public TMDBResponse Execute(String section, String command, HashMap<String, String> QueryParams, boolean blocking) throws MalformedURLException, IOException, RateLimitException
    {
        
        
        return Execute(section, -1, command , QueryParams, blocking);
    }
    
    /**
     * Calls {@code section/id}, for example {@code movie/603}.
     *
     * @param section  The first part of the path, for example {@code movie}, {@code tv} or {@code search}
     * @param id       The ID, or -1 to leave it out
     * @param blocking If true, wait and retry when TMDB's rate limit is reached. If false, a {@link RateLimitException} is thrown instead
     * @return The response. For an error status other than 401 and 429 this is an unsuccessful response with no data
     * @throws MalformedURLException If the URL is invalid
     * @throws IOException If the call fails or the response cannot be read
     * @throws RateLimitException If the rate limit was reached and {@code blocking} is false
     * @throws APIKeyException If TMDB rejects the API key
     */
    public TMDBResponse Execute(String section, int id, boolean blocking) throws MalformedURLException, IOException, RateLimitException
    {
        
        
        return Execute(section, id, null , null, blocking);
    }
    /**
     * Calls {@code section/id/command}, for example {@code movie/603/credits}.
     *
     * @param section  The first part of the path, for example {@code movie}, {@code tv} or {@code search}
     * @param id       The ID, or -1 to leave it out
     * @param command  The last part of the path
     * @param blocking If true, wait and retry when TMDB's rate limit is reached. If false, a {@link RateLimitException} is thrown instead
     * @return The response. For an error status other than 401 and 429 this is an unsuccessful response with no data
     * @throws MalformedURLException If the URL is invalid
     * @throws IOException If the call fails or the response cannot be read
     * @throws RateLimitException If the rate limit was reached and {@code blocking} is false
     * @throws APIKeyException If TMDB rejects the API key
     */
    public TMDBResponse Execute(String section, int id, String command, boolean blocking) throws MalformedURLException, IOException, RateLimitException
    {
        
        
        return Execute(section, id, command , null, blocking);
    }
    
    /**
     * Calls {@code section/id/command} with query parameters.
     *
     * @param section  The first part of the path, for example {@code movie}, {@code tv} or {@code search}
     * @param id          The ID, or -1 to leave it out
     * @param command     The last part of the path
     * @param QueryParams Query parameters to add, or null. The values are URL encoded
     * @param blocking If true, wait and retry when TMDB's rate limit is reached. If false, a {@link RateLimitException} is thrown instead
     * @return The response. For an error status other than 401 and 429 this is an unsuccessful response with no data
     * @throws MalformedURLException If the URL is invalid
     * @throws IOException If the call fails or the response cannot be read
     * @throws RateLimitException If the rate limit was reached and {@code blocking} is false
     * @throws APIKeyException If TMDB rejects the API key
     */
    public TMDBResponse Execute(String section, int id, String command, HashMap<String, String> QueryParams, boolean blocking) throws MalformedURLException, IOException, RateLimitException    
    {
        
        
        return Execute(section, id, null, -1, null, -1, command , QueryParams, blocking);
    }
    
    /**
     * Calls {@code section/id/secondarySection/secondaryId}, for example {@code tv/1396/season/1}.
     *
     * @param section  The first part of the path, for example {@code movie}, {@code tv} or {@code search}
     * @param id               The ID, or -1 to leave it out
     * @param secondarySection The second part of the path
     * @param secondaryId      The second ID. -1 leaves out the secondary section and ID
     * @param blocking If true, wait and retry when TMDB's rate limit is reached. If false, a {@link RateLimitException} is thrown instead
     * @return The response. For an error status other than 401 and 429 this is an unsuccessful response with no data
     * @throws MalformedURLException If the URL is invalid
     * @throws IOException If the call fails or the response cannot be read
     * @throws RateLimitException If the rate limit was reached and {@code blocking} is false
     * @throws APIKeyException If TMDB rejects the API key
     */
    public TMDBResponse Execute(String section, int id, String secondarySection, int secondaryId, boolean blocking) throws MalformedURLException, IOException, RateLimitException    
    {
        
        
        return Execute(section, id, secondarySection, secondaryId, null, -1, null , null, blocking);
    }
    
    /**
     * Calls {@code section/id/secondarySection/secondaryId/command}, for example {@code tv/1396/season/1/images}.
     *
     * @param section  The first part of the path, for example {@code movie}, {@code tv} or {@code search}
     * @param id               The ID, or -1 to leave it out
     * @param secondarySection The second part of the path
     * @param secondaryId      The second ID. -1 leaves out the secondary section and ID
     * @param command          The last part of the path
     * @param blocking If true, wait and retry when TMDB's rate limit is reached. If false, a {@link RateLimitException} is thrown instead
     * @return The response. For an error status other than 401 and 429 this is an unsuccessful response with no data
     * @throws MalformedURLException If the URL is invalid
     * @throws IOException If the call fails or the response cannot be read
     * @throws RateLimitException If the rate limit was reached and {@code blocking} is false
     * @throws APIKeyException If TMDB rejects the API key
     */
    public TMDBResponse Execute(String section, int id, String secondarySection, int secondaryId, String command, boolean blocking) throws MalformedURLException, IOException, RateLimitException    
    {
        
        
        return Execute(section, id, secondarySection, secondaryId, null, -1, command , null, blocking);
    }
    
    /**
     * Calls {@code section/command}. Note that {@code secondarySection} is left out of the URL, because it is only used together with a secondary ID and this overload passes -1.
     *
     * @param section  The first part of the path, for example {@code movie}, {@code tv} or {@code search}
     * @param secondarySection Not used in the URL, see above
     * @param command          The last part of the path
     * @param blocking If true, wait and retry when TMDB's rate limit is reached. If false, a {@link RateLimitException} is thrown instead
     * @return The response. For an error status other than 401 and 429 this is an unsuccessful response with no data
     * @throws MalformedURLException If the URL is invalid
     * @throws IOException If the call fails or the response cannot be read
     * @throws RateLimitException If the rate limit was reached and {@code blocking} is false
     * @throws APIKeyException If TMDB rejects the API key
     */
    public TMDBResponse Execute(String section, String secondarySection, String command, boolean blocking) throws MalformedURLException, IOException, RateLimitException    
    {
        return Execute(section, -1, secondarySection, -1, null, -1, command , null, blocking);
    }
    
    /**
     * Calls {@code section/id/secondarySection/secondaryId/tertiarySection/tertiaryId/command}, for example {@code tv/1396/season/1/episode/2/images}.
     *
     * @param section  The first part of the path, for example {@code movie}, {@code tv} or {@code search}
     * @param id               The ID, or -1 to leave it out
     * @param secondarySection The second part of the path
     * @param secondaryId      The second ID. -1 leaves out the secondary section and ID
     * @param tertiarySection  The third part of the path
     * @param tertiaryId       The third ID. -1 leaves out the tertiary section and ID
     * @param command          The last part of the path
     * @param blocking If true, wait and retry when TMDB's rate limit is reached. If false, a {@link RateLimitException} is thrown instead
     * @return The response. For an error status other than 401 and 429 this is an unsuccessful response with no data
     * @throws MalformedURLException If the URL is invalid
     * @throws IOException If the call fails or the response cannot be read
     * @throws RateLimitException If the rate limit was reached and {@code blocking} is false
     * @throws APIKeyException If TMDB rejects the API key
     */
    public TMDBResponse Execute(String section, int id, String secondarySection, int secondaryId, String tertiarySection, int tertiaryId, String command, boolean blocking) throws MalformedURLException, IOException, RateLimitException    
    {
        
        
        return Execute(section, id, secondarySection, secondaryId, tertiarySection, tertiaryId, command , null, blocking);
    }
    
    /**
     * Builds the URL from all of its parts and makes the call. The other {@code Execute} methods call this one.
     *
     * @param section  The first part of the path, for example {@code movie}, {@code tv} or {@code search}
     * @param id               The ID, or -1 to leave it out
     * @param secondarySection The second part of the path
     * @param secondaryId      The second ID. -1 leaves out the secondary section and ID
     * @param tertiarySection  The third part of the path
     * @param tertiaryId       The third ID. -1 leaves out the tertiary section and ID
     * @param command          The last part of the path
     * @param QueryParams      Query parameters to add, or null. The values are URL encoded
     * @param blocking If true, wait and retry when TMDB's rate limit is reached. If false, a {@link RateLimitException} is thrown instead
     * @return The response. For an error status other than 401 and 429 this is an unsuccessful response with no data
     * @throws MalformedURLException If the URL is invalid
     * @throws IOException If the call fails or the response cannot be read
     * @throws RateLimitException If the rate limit was reached and {@code blocking} is false
     * @throws APIKeyException If TMDB rejects the API key
     */
    public TMDBResponse Execute(String section, int id, String secondarySection, int secondaryId, String tertiarySection, int tertiaryId, String command, HashMap<String, String> QueryParams, boolean blocking) throws MalformedURLException, IOException, RateLimitException
    {
        // Build the path one optional part at a time. -1 or a missing name means the part is not used
        String url = BASE_URL + section;
        
        LOG.log(Level.INFO, "Parameters [Section: {0}, ID: {1}, SecondarySection: {2}, SecondaryID: {3}, TertiaryIDSection: {4}, TertiaryID: {5}, Command: {6}, QueryParams: {7}, Blocking: {8}]", new Object [] {section, id, secondarySection, secondaryId, tertiarySection, tertiaryId, command, QueryParams, blocking});
        
        if(id != -1)
        {
            url += "/" + id;
        }
        
        if(secondarySection != null && !secondarySection.isEmpty() && secondaryId != -1)
        {
            url += "/" + secondarySection + "/" + secondaryId;
        }
        
        if(tertiarySection != null && !tertiarySection.isEmpty() && tertiaryId != -1)
        {
            url += "/" + tertiarySection + "/" + tertiaryId;
        }
        
        if(command != null && !command.isEmpty())
        {
            url += "/" + command;
        }
        
        // The API key starts the query string, so extra parameters are always added with &
        url += "?api_key=" + this.GetAPIKey();    
        
        // Add the query parameters. The values are URL encoded, the keys are used as given
        if(QueryParams != null)
        {
            String [] keys = new String[QueryParams.keySet().size()];
            
            keys = QueryParams.keySet().toArray(keys);

            for(int i = 0; i < keys.length; i++)
            {
                url += "&" + keys[i] + "=" + URLEncoder.encode(QueryParams.get(keys[i]), "UTF-8");
                //URLEncoder.encode(QueryParams.get(keys[i]), "UTF-8");
            }
            
        }
        
        return ExecuteBase(url, blocking);
    }
    
    /**
     * Makes the HTTP call and turns the result into a {@link TMDBResponse}.
     *
     * <ul>
     * <li>Status below 400: the body and rate limit headers are returned.</li>
     * <li>429: if {@code blocking} is true, closes the connection, waits for the {@code Retry-After}
     * seconds and tries again, otherwise throws {@link RateLimitException}. The retry has no upper limit.</li>
     * <li>401: throws {@link APIKeyException}.</li>
     * <li>Any other status: returns an unsuccessful response with no data.</li>
     * </ul>
     *
     * @param url      The complete URL including the API key
     * @param blocking Whether to wait and retry after a 429
     * @return The response
     * @throws MalformedURLException If the URL is invalid
     * @throws IOException If the call fails or the response cannot be read
     * @throws RateLimitException If the rate limit was reached and {@code blocking} is false
     */
    private TMDBResponse ExecuteBase(String url, boolean blocking) throws MalformedURLException, IOException, RateLimitException
    {
        // A loop instead of recursion, so every attempt closes its connection before the next one starts
        while(true)
        {
            HttpURLConnection con = null;
            int retryAfter = 0;
            
            try
            {
                // Open the connection. Caching is off so every call asks TMDB
                con = (HttpURLConnection) new URL(url).openConnection();
                
                con.setConnectTimeout(CONNECT_TIMEOUT);
                con.setUseCaches(false);
                
                int statusCode = con.getResponseCode();
                
                // Success: read the body as UTF-8 and pick up the rate limit headers
                if(statusCode < 400)
                {
                    String rateLimitString = con.getHeaderField(TMDBResponse.RATE_LIMIT_KEY);
                    String rateLimitRemainingString = con.getHeaderField(TMDBResponse.RATE_LIMIT_REMAINING_KEY);
                    String rateLimitResetString = con.getHeaderField(TMDBResponse.RATE_LIMIT_RESET_KEY);
                    
                    StringBuilder output = new StringBuilder();
                    String temp;
                    
                    // Closing the reader also closes the underlying stream, even if reading fails
                    try(BufferedReader reader = new BufferedReader(new InputStreamReader(con.getInputStream(), "UTF-8")))
                    {
                        // Join the lines into one string. JSON does not need the line breaks
                        while((temp = reader.readLine()) != null)
                        {
                            output.append(temp);
                        }
                    }
                    
                    return new TMDBResponse(statusCode, output.toString(), rateLimitString, rateLimitRemainingString, rateLimitResetString);
                }
                // 429: the rate limit was reached. Retry-After is how many seconds to wait
                else if(statusCode == 429)
                {
                    retryAfter = Integer.parseInt(con.getHeaderField(TMDBResponse.RETRY_AFTER));
                    
                    System.out.println("Rate Limit Reached...");
                    System.out.println("Retry After: " + retryAfter);
                    
                    // A blocking caller waits and tries again. Any other caller gets a RateLimitException
                    if(!blocking)
                    {
                        throw new RateLimitException("TMDB Rate limit was exceeded and blocking call was not true");
                    }
                }
                // 401: the key was rejected. The exception is unchecked because retrying cannot help
                else if(statusCode == 401)
                {
                    throw new APIKeyException("The API key that was provided was rejected by the server");
                }
                // 404 and every other error status: return an unsuccessful response with no data
                else
                {
                    return new TMDBResponse(statusCode, false);
                }
            }
            finally
            {
                // Always release the connection. On a 429 this happens before the wait below
                if(con != null)
                {
                    con.disconnect();
                }
            }
            
            // Only a blocking call that hit the rate limit gets here. Wait, then loop to repeat the same
            // call. The number of retries is not limited
            System.out.println("Blocking call is true.  Sleeping for " + retryAfter + " seconds");
            
            try 
            {
                Thread.sleep(1000 * (retryAfter));
            } 
            catch (InterruptedException ex) 
            {
                System.out.println("Threw an exception attempting to sleep");
            }
        }
    }
}
