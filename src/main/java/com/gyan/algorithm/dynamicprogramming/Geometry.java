package com.gyan.algorithm.dynamicprogramming;

import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

public class Geometry {

    //rectangle mania
    public static int solve1(Point[] coords){
        Set<String> coordsTable = getCoordsTable(coords);
        return getRectangleCount(coords,coordsTable);
    }

    public static Set<String> getCoordsTable(Point[] coords){
        Set<String> coordsTable = new HashSet<>();
        for (Point coord:coords){
            String coordString = coorToString(coord);
            coordsTable.add(coordString);
        }
        return coordsTable;
    }
    public static int getRectangleCount(Point[] coords,Set<String> coordsTable){
        int rectangleCount = 0;
        for (Point coord1:coords){
            for (Point coord2:coords){
                if(!isInUpperRight(coord1,coord2)){
                    continue;
                }
                String upperCoordString  = coorToString(Point.of(coord1.x,coord2.y));
                String rightCoordString =coorToString(Point.of(coord2.x,coord1.y));
                if(coordsTable.contains(upperCoordString) && coordsTable.contains(rightCoordString))
                    rectangleCount++;
            }
        }
        return rectangleCount;
    }

    public static boolean isInUpperRight(Point coord1,Point coord2){
        return coord2.x>coord1.x && coord2.y> coord1.y;
    }
    public static String coorToString(Point coord){
        return Integer.toString(coord.x)+"-"+Integer.toString(coord.y);
    }


    static class Point{
        int x;
        int y;

        public Point(int x,int y) {
            this.x =x;
            this.y = y;
        }

        public static Point of(int x,int y){
          return   new Point(x,y);
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (o == null || getClass() != o.getClass()) return false;
            Point point = (Point) o;
            return x == point.x && y == point.y;
        }

        @Override
        public int hashCode() {
            return Objects.hash(x, y);
        }
    }
}
