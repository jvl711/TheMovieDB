package jvl.tmdb;


public class Version
{
    private final static String BUILDTIME = "12/08/2025 16:28:08";
    private final static String BUILDNUMBER = "646";
    private final static String VERSION = "1.0.7";
    
    public static String getVersion()
    {
        return VERSION;
    }
    
    public static String getBuildNumber()
    {
        return BUILDNUMBER;
    }

    public static String getBuildTime()
    {
        return BUILDTIME;
    }
}
