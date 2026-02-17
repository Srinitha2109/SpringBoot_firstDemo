package org.example.firstdemo.dao;

import org.example.firstdemo.entity.Movie;

public interface MovieDao {
    Movie save(Movie movie);
    int deleteById(int id);
    boolean existsById(int id);
}