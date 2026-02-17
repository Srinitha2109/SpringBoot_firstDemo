package org.example.firstdemo.service;

import org.example.firstdemo.dao.MovieDao;
import org.example.firstdemo.entity.Movie;

public class MovieServiceImpl implements MovieService{
    private final MovieDao movieDao;
    public MovieServiceImpl (MovieDao movieDao){
        this.movieDao=movieDao;
    }
    @Override
    public Movie save(Movie movie) {
        if (movie == null || movie.getTitle() == null || movie.getTitle().isEmpty()) {
            System.out.println("Invalid movie data provided !!!");
            return null;
        }
        return movieDao.save(movie);
    }
    @Override
    public int deleteById(int id){
        if(!movieDao.existsById(id)){
            return 0;
        }
        return movieDao.deleteById(id);
    }
}