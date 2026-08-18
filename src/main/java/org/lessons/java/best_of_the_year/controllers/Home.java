package org.lessons.java.best_of_the_year.controllers;

import java.util.ArrayList;
import java.util.Collections;

import org.lessons.java.best_of_the_year.classes.Movie;
import org.lessons.java.best_of_the_year.classes.Song;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/")
public class Home {

    @GetMapping("/")
    public String home(Model model, @RequestParam String name) {

        model.addAttribute("name", name);
        return "bestOfTheYear";

    }

    @GetMapping("/movies")
    public String movies(Model model) {
        ArrayList<Movie> bestMovies = getBestMovies();

        model.addAttribute("bestMovies", bestMovies);
        return "movies";
    }

    @GetMapping("/movies/{id}")
    public String movieById(Model model, @PathVariable int id) {
        ArrayList<Movie> bestMovies = getBestMovies();
        Movie bestMovie = null;
        for (Movie movie : bestMovies) {
            if (movie.getId() == id) {
                bestMovie = movie;
            }
        }
        model.addAttribute("movie", bestMovie);
        return "movies";
    }

    @GetMapping("/songs")
    public String songs(Model model) {
        ArrayList<Song> bestSongs = getBestSongs();

        model.addAttribute("bestSongs", bestSongs);
        return "songs";
    }

    @GetMapping("/songs/{id}")
    public String songById(Model model, @PathVariable int id) {
        ArrayList<Song> bestSongs = getBestSongs();
        Song bestSong = null;
        for (Song song : bestSongs) {
            if (song.getId() == id) {
                bestSong = song;
            }
        }
        model.addAttribute("song", bestSong);
        return "songs";
    }

    private ArrayList<Movie> getBestMovies() {

        Movie spiderman = new Movie(1, "Spiderman: Brand New Day");
        Movie odissea = new Movie(2, "Odyssey");
        Movie batman = new Movie(3, "The Batman");

        ArrayList<Movie> bestMovies = new ArrayList<>();
        Collections.addAll(bestMovies, spiderman, odissea, batman);

        return bestMovies;
    }

    private ArrayList<Song> getBestSongs() {
        Song romanEmpire = new Song(1, "Roman Empire");
        Song sevenRings = new Song(2, "7 rings");
        Song ordinary = new Song(3, "Ordinary");

        ArrayList<Song> bestSongs = new ArrayList<>();
        Collections.addAll(bestSongs, romanEmpire, sevenRings, ordinary);

        return bestSongs;
    }

}
