package com.gyan.datastructure;

import java.util.*;

public class MovieRecommendation {


    Map<String, List<MovieInfo>> graph;
    Map<String,Integer> movieRating;

    public MovieRecommendation(Map<String,Integer> movieRating,String[][] similarMovie){
      graph = new HashMap<>();
      this.movieRating=movieRating;
        for(String[] similar:similarMovie){
            graph.computeIfAbsent(similar[0],k->new ArrayList<>()).add(new MovieInfo(similar[1],movieRating.get(similar[1])));
        }



    }

    public String getRecommendation(String name){
        List<MovieInfo> output = new ArrayList<>();
        Set<String> visited = new HashSet<>();
        visited.add(name);
        findNeighbours(name,output,visited);
        Collections.sort(output,Comparator.comparingInt(m->-m.rating));
        return output.get(0).movieName;
    }

    public void findNeighbours(String name,List<MovieInfo> output,Set<String> visited){

        for (MovieInfo movieInfo:graph.getOrDefault(name,new ArrayList<>())){
            if(!visited.contains(movieInfo)){
                visited.add(movieInfo.movieName);
                output.add(movieInfo);
                findNeighbours(movieInfo.movieName,output,visited);
            }
        }
    }
    public String getRecommendedMovie(String name){
        Set<String> visited = new HashSet<>();
        visited.add(name);
        MovieInfo output = new MovieInfo(name,movieRating.get(name));
         getRecommendedMovie(name,visited,output);
         return output.movieName;
    }
    public  void getRecommendedMovie(String name,Set<String> visited,MovieInfo output){


        for (MovieInfo movie:graph.getOrDefault(name,new ArrayList<>())){
            if(!visited.contains(movie.movieName) && movie.rating>output.rating){
                output.movieName = movie.movieName;
                output.rating=movie.rating;
                visited.add(movie.movieName);
                getRecommendedMovie(movie.movieName,visited,output);
            }
        }

    }


    static class MovieInfo{
        String movieName;
        int rating;

        public MovieInfo(String movieName, int rating) {
            this.movieName = movieName;
            this.rating = rating;
        }


    }
}
