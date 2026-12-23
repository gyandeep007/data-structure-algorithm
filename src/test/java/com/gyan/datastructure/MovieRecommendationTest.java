package com.gyan.datastructure;

import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class MovieRecommendationTest {

    @Test
    void getRecommendation() {

        Map<String,Integer> ratings = new HashMap<>();
        ratings.put("a",6);
        ratings.put("b",7);
        ratings.put("c",8);
        ratings.put("d",11);
        ratings.put("f",10);
        ratings.put("g",15);
        String[][] similar = {
                {"a","c"},
               // {"a","f"},
                {"b","c"},
                {"c","d"},
                {"f","g"}
        };
        MovieRecommendation movieRecommendation = new MovieRecommendation(ratings,similar);
        String a = movieRecommendation.getRecommendedMovie("a");
        System.out.println(a);

    }

    @Test
    void getRecommendedMovie() {
    }
}
