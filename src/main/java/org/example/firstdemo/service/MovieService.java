package org.example.firstdemo.service;

import org.example.firstdemo.entity.Movie;

public interface MovieService {
    Movie save(Movie movie);
    int deleteById(int id);
}