
package jvl.tmdb;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.IOException;
import java.io.PrintStream;
import jvl.tmdb.model.Configuration;

/**
 * Base class for the TMDB models that are built from one JSON response. It keeps the raw JSON so the
 * model can be written to a cache file unchanged with {@link #save(File)}, and reads it back with
 * {@link #constructModel(File, Configuration)}. Subclasses implement {@link #constructModel(String, Configuration)}
 * and normally expose it through static {@code parse} methods.
 *
 * @param <T> The concrete model type that is returned by the parse methods
 */
public abstract class AbstractTMDBModel<T>
{
    /**
     * The JSON text the model was built from. Written out by {@link #save(File)}.
     */
    protected String raw_json;
    /**
     * The TMDB configuration, used to build image URLs.
     */
    protected Configuration config;
    /**
     * The TMDB ID of the item. 0 when the model has no ID.
     */
    protected int tmdb_id;
    
    /**
     * @return The TMDB ID of the item
     */
    public int getTmdbID() 
    {
        return tmdb_id;
    }
    
    /**
     * @return The TMDB configuration the model was built with
     */
    public Configuration getConfiguration()
    {
        return config;
    }
    
    /**
     * Reads a file and builds the model from its text. The whole file is joined into one string without
     * line breaks, which is fine for JSON.
     *
     * @param file   The file to read, normally one written by {@link #save(File)}
     * @param config The TMDB configuration
     * @return The model
     * @throws FileNotFoundException If the file does not exist
     * @throws IOException If the file cannot be read
     */
    protected T constructModel(File file, Configuration config) throws FileNotFoundException, IOException
    {
        BufferedReader reader = null;
        String line = null;
        String data = "";

        try
        {
            reader = new BufferedReader(new FileReader(file));
            
            while((line = reader.readLine()) != null)
            {
                data += line;
            }
        }
        finally
        {
            if(reader != null)
            {
                reader.close();
            }
        }
        
        
        return constructModel(data, config);
    }
    
    /**
     * Writes the raw JSON the model was built from to a file. An existing file is deleted first and
     * missing parent folders are created.
     *
     * @param file The file to write
     * @throws FileNotFoundException If the file cannot be created
     */
    public void save(File file) throws FileNotFoundException
    {
        //Delete the file if it exists.
        if(file.exists())
        {
            file.delete();
        }
        
        //Create the parent directories if they do not exist
        file.getParentFile().mkdirs();
        
        PrintStream out = new PrintStream(new FileOutputStream(file, false));
        out.print(this.raw_json);
        out.flush();
        out.close();
    }
    
    /**
     * Builds the model from JSON text. Implementations store the raw text in {@link #raw_json} and the
     * configuration in {@link #config}, then read their fields.
     *
     * @param data   The JSON text
     * @param config The TMDB configuration
     * @return This model, filled in
     */
    protected abstract T constructModel(String data, Configuration config);
    
    
}
