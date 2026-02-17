package org.example.firstdemo.entity;

public class Movie {
    private int id;
    private String title;
    private String director;
    private String Genre;

    public Movie(int id, String title, String director, String genre) {
        this.id = id;
        this.title = title;
        this.director = director;
        Genre = genre;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDirector() {
        return director;
    }

    public void setDirector(String director) {
        this.director = director;
    }

    public String getGenre() {
        return Genre;
    }

    public void setGenre(String genre) {
        Genre = genre;
    }

    @Override
    public String toString() {
        return "Movie{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", director='" + director + '\'' +
                ", Genre='" + Genre + '\'' +
                '}';
    }
}