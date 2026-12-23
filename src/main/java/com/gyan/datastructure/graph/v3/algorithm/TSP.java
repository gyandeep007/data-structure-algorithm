package com.gyan.datastructure.graph.v3.algorithm;

import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class TSP {

  static int[][] dp ;
    @Getter
    @Setter
    static class City{
        int x;
        int y;
        public City() {
          x = (int)Math.random()*100;
          y = (int)Math.random()*100;
        }

        public City(int x, int y) {
            this.x = x;
            this.y = y;
        }

        public double distanceTo(City other){
            int xDistance = this.x-other.x;
            int yDistance = this.y-other.y;
            return Math.sqrt(xDistance*xDistance+yDistance*yDistance);
        }

        @Override
        public String toString() {
            return "City{" +
                    "x=" + x +
                    ", y=" + y +
                    '}';
        }
    }

    static class  SingleTour{
        private List<City> tour = new ArrayList<>();
        int distance = 0;

        public SingleTour() {
            for (int i = 0; i <Repository.cities.size() ; i++) {
               tour.add(null);
            }
        }

        public SingleTour(List<City> cities) {
            List<City> currentTour = new ArrayList<>();
            for (int i = 0; i <cities.size() ; i++) {
                currentTour.add(null);
            }
            for (int i = 0; i <cities.size() ; i++) {
                currentTour.set(i, cities.get(i));
            }
            this.tour = currentTour;
        }

        public List<City> getTour() {
            return tour;
        }



        public int getDistance() {
            return distance;
        }

        public void setDistance(int distance) {
            this.distance = distance;
        }

        public void generateIndividual(){
            for (int i = 0; i <Repository.cities.size() ; i++) {
             setCity(i,Repository.getCity(i));
            }
            Collections.shuffle(tour);
        }

        private void setCity(int i, City city) {
            this.tour.set(i,city);
            this.distance = 0;
        }
        public City getCity(int i){
            return tour.get(i);
        }

        public int tourSize(){
            return tour.size();
        }

        @Override
        public String toString() {
            return "SingleTour{" +
                    "tour=" + tour +
                    '}';
        }
    }

    static class Repository{
        private static List<City>  cities = new ArrayList<>();

        public static void addCity(City city){
            cities.add(city);
        }
        public static City getCity(int index){
          return   cities.get(index);
        }
    }

    //2nd way using bitmasking
    public static int tsp(int[][] graph,int setOfCities,int city,int n){
        if(setOfCities == (1<<n)-1)
            return graph[city][0];
        int ans = Integer.MAX_VALUE;
        for (int choice = 0; choice <n ; choice++) {
            if((setOfCities & 1<<choice)==0){
                int tempAns = graph[city][choice]+tsp(graph,setOfCities|(1<<choice),choice,n);
                ans = Math.min(ans,tempAns);
            }
        }
        return ans;
    }

    //adding memoization
    public static int tspDp(int[][] graph,int setOfCities,int city,int n){
        if(setOfCities == (1<<n)-1)
            return graph[city][0];
        if(dp[setOfCities][city] !=-1)
            return dp[setOfCities][city];
        int ans = Integer.MAX_VALUE;
        for (int choice = 0; choice <n ; choice++) {
            if((setOfCities & 1<<choice)==0){
                int tempAns = graph[city][choice]+tspDp(graph,setOfCities|(1<<choice),choice,n);
                ans = Math.min(ans,tempAns);
            }
        }
        return dp[setOfCities][city] = ans;
    }
}
