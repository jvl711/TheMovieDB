
package jvl.tmdb.model;


/**
 * The kind of image. It decides which list of sizes in the {@link Configuration} applies to an {@link Image}.
 */
public enum ImageType 
{
    
    /**
     * Poster artwork, tall.
     */
    POSTER(1, "Poster") ,
    /**
     * Backdrop artwork, wide.
     */
    BACKDROP(2, "Backdrop"),
    /**
     * An episode still, a frame from the episode.
     */
    STILLS(3, "Stills");
    
    private int value;
    private String name;

    private ImageType(int value, String name)
    {
        this.name = name;
        this.value = value;
    }
    
    /**
     * @return The display name, for example {@code Poster}
     */
    public String getName()
    {
        return this.name;
    }
}
