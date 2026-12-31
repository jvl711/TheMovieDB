/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package jvl.tmdb;

import java.io.File;


/**
 * Base class for small TMDB objects that are one entry inside a larger response (for example a single
 * release date or content rating). Unlike {@link AbstractTMDBModel} these objects are not saved to
 * the cache on their own, so there is nothing shared to put here yet.
 *
 * @param <T> The concrete object type
 */
public abstract class AbstractTMDBObject<T>
{

    //public abstract T parseString(String data);
    
    //public abstract static Object parseFile(File file);
    
}
