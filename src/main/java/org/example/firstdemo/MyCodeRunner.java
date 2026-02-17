package org.example.firstdemo;

import org.example.firstdemo.entity.Movie;
import org.example.firstdemo.service.MovieService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.stereotype.Component;

@Component
public class MyCodeRunner implements CommandLineRunner {

    @Override
    public void run(String... args) throws Exception {
        System.out.println("Hi , I am running!!!");
        AnnotationConfigApplicationContext ctxt = new AnnotationConfigApplicationContext(MyCustomAppConfig.class);
        MovieService movieService = ctxt.getBean(MovieService.class);
        Movie m = new Movie(1, "Shole", "Ramesh", "Action");
        System.out.println("Added movie: " + movieService.save(m));
        ctxt.close();
    }
}
