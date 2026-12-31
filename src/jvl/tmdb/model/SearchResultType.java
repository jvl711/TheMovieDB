/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package jvl.tmdb.model;

/**
 * The kind of item a search returns. It tells {@link SearchResults#parseString(String, SearchResultType, String)}
 * which result class to build.
 *
 * @author jolewis
 */
public enum SearchResultType 
{

    /**
     * A movie search.
     */
    MOVIE(1),
    /**
     * A TV show search.
     */
    SHOWS(2);
    
    int value;
    
    private SearchResultType(int value)
    {
        this.value = value;
    }
    
}
