package org.example.firstdemo.dao;

import org.example.firstdemo.entity.Movie;

import java.util.HashMap;
import java.util.Map;


public class MovieDaoImpl implements MovieDao{
    Map<Integer,Movie> movies=new HashMap<>();
    @Override
    public Movie save(Movie movie){
        movies.put(movie.getId(),movie);
        return movie;
    }

    @Override
    public int deleteById(int id){
        if(movies.containsKey(id)){
            movies.remove(id);
            return id;
        }
        return 0;
    }
    @Override
    public boolean existsById(int id){
        return movies.containsKey(id);
    }
}