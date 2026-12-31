package jvl.tmdb.model;

import jvl.tmdb.AbstractTMDBObject;
import org.json.JSONObject;

/**
 * A single content rating (parental rating) for a TV show in one country, as returned in the
 * {@code results} array of the TMDB {@code tv/{id}/content_ratings} call. For the United States
 * the rating is a TV Parental Guidelines value such as {@code TV-MA}.
 *
 * <p>Only the country and the rating are kept. The {@code descriptors} field in the response is
 * not used.</p>
 *
 * @author jvl711
 */
public class ShowContentRating extends AbstractTMDBObject
{
    private String raw_json;
    private Configuration config;

    private String countryCode;
    private String rating;

    /**
     * Parses one entry of the {@code results} array.
     *
     * @param data   The JSON text of one entry, for example {@code {"iso_3166_1":"US","rating":"TV-MA"}}
     * @param config The TMDB configuration
     * @return The parsed rating. Missing fields are empty strings, never null
     */
    public static ShowContentRating parseString(String data, Configuration config)
    {
        ShowContentRating contentRating = new ShowContentRating();
        contentRating.config = config;
        contentRating.raw_json = data;

        JSONObject json = new JSONObject(data);

        contentRating.countryCode = json.optString("iso_3166_1");
        contentRating.rating = json.optString("rating");

        return contentRating;
    }

    /**
     * @return The ISO 3166-1 country code, for example {@code US}. Empty if not present
     */
    public String getCountryCode()
    {
        return countryCode;
    }

    /**
     * For the United States this is the parental rating, for example {@code TV-14}.
     *
     * @return The rating text. Empty if not present
     */
    public String getRating()
    {
        return rating;
    }
}
