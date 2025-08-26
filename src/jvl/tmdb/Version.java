package jvl.tmdb;


public class Version
{
    private final static String BUILDTIME = "08/25/2025 18:19:57";
    private final static String BUILDNUMBER = "494";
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
