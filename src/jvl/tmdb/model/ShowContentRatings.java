package jvl.tmdb.model;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import jvl.tmdb.AbstractTMDBModel;
import org.json.JSONArray;
import org.json.JSONObject;

/**
 * The content ratings (parental ratings) of a TV show for every country TMDB has one for, parsed
 * from the {@code tv/{id}/content_ratings} call. Use {@link #getParentalRating()} to get the
 * United States rating.
 *
 * @author jvl711
 */
public class ShowContentRatings extends AbstractTMDBModel<ShowContentRatings>
{
    private ArrayList<ShowContentRating> contentRatings;

    /**
     * @return The ratings for all countries, never null
     */
    public ArrayList<ShowContentRating> getContentRatings()
    {
        return this.contentRatings;
    }

    /**
     * Looks for the United States rating of the show.
     *
     * @return The first non-empty US rating, for example {@code TV-MA}, or an empty string if
     *         there is none
     */
    public String getParentalRating()
    {
        for(ShowContentRating contentRating : this.contentRatings)
        {
            if(contentRating.getCountryCode().equalsIgnoreCase("US") && !contentRating.getRating().isEmpty())
            {
                return contentRating.getRating();
            }
        }

        return "";
    }

    /**
     * Parses a content ratings response.
     *
     * @param data   The JSON text
     * @param config The TMDB configuration
     * @return The parsed ratings
     */
    public static ShowContentRatings parse(String data, Configuration config)
    {
        return new ShowContentRatings().constructModel(data, config);
    }

    /**
     * Parses a content ratings response from a saved cache file.
     *
     * @param data   The file to read
     * @param config The TMDB configuration
     * @return The parsed ratings
     * @throws IOException If the file cannot be read
     */
    public static ShowContentRatings parse(File data, Configuration config) throws IOException
    {
        return new ShowContentRatings().constructModel(data, config);
    }

    @Override
    protected ShowContentRatings constructModel(String data, Configuration config)
    {
        this.config = config;
        this.contentRatings = new ArrayList<ShowContentRating>();

        this.raw_json = data;

        JSONObject json = new JSONObject(data);

        // A missing results key gives an empty list instead of an exception
        JSONArray results = json.optJSONArray("results");

        if(results == null)
        {
            return this;
        }

        for(int i = 0; i < results.length(); i++)
        {
            ShowContentRating contentRating = ShowContentRating.parseString(results.getJSONObject(i).toString(), config);

            // Skip entries without a country, as MovieReleases does
            if(!contentRating.getCountryCode().isEmpty())
            {
                this.contentRatings.add(contentRating);
            }
        }

        return this;
    }
}
