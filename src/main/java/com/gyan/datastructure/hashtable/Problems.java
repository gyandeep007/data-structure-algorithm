package com.gyan.datastructure.hashtable;

import java.util.*;

public class Problems {

    //majority element greater than k
    public static int getMajorityElement(int[] arr,int k){
        Map<Integer,Integer> map = new HashMap<>();
        for (int i = 0; i <arr.length ; i++) {
            map.put(arr[i],map.getOrDefault(arr[i],0)+1 );
        }

        for (int i: map.keySet()) {
            int temp = map.get(i);
            if (temp > k)
                return i;
        }
        return -1;
    }

    public static boolean isAnagram(String s,String t){

//        if(s.length() != t.length())
//            return false;
        Map<Character, Integer> map = new HashMap();
        for (char c:s.toCharArray()) {
            map.put(c,map.getOrDefault(c,0)+1);
        }

        for (char c:t.toCharArray()) {
            if(!map.containsKey(c))
                return false;
            if(map.get(c)==1)
                map.remove(c);
            else
                map.put(c,map.get(c)-1);
        }
        return map.isEmpty();
    }

    public static int maxSubarrayLength(int[] arr){
        Map<Integer, Integer> map = new HashMap<>();
        int len=0;
        int sum=0;
        for (int i = 0; i <arr.length ; i++) {
            sum +=arr[i];
            if(map.containsKey(sum))
                len=Math.max(len,i-map.get(sum));
            else
                map.put(sum,i);
        }
        return len;
    }

    public static int countSubarraySumK(int [] arr,int k){
        Map<Integer, Integer> map = new HashMap<>();
        map.put(0,1);
        int sum=0;
        int ans = 0;
        for (int i = 0; i <arr.length ; i++) {
            sum+=arr[i];
            if(map.containsKey(sum-k)) {
                ans += map.get(sum) + 1;
                map.put(sum, ans);
            }
            else
                map.put(sum,1);

        }
        return ans;

    }

    //two sum problem
    public static void solve1(int[] arr,int sum){
        Map<Integer, Integer> table = new HashMap<>();
        for (int i = 0; i < arr.length; i++) {
            if(table.containsKey(sum-arr[i]))
                System.out.println(String.format("sum exist with index %d and %d",i,table.get(sum-arr[i])));
            else
                table.put(arr[i],i);
        }
    }


    //given points find minimum area rectangle
    public static int minimumAreaRectangle(int[][] points){
        Set<Point> pointSet = new HashSet<>();
        for (int[] point:points){
            pointSet.add(Point.of(point[0],point[1]));
        }
        int minArea = Integer.MAX_VALUE;
        for (int i=0;i<points.length;i++){
            for (int j=i+1;j<points.length;j++){
                Point p1 = Point.of(points[i][0],points[i][1]);
                Point p2 = Point.of(points[j][0],points[j][1]);
                if(p1.x == p2.x || p1.y==p2.y){
                    continue;
                }

                Point p3 = Point.of(p1.x,p2.y);
                Point p4 = Point.of(p2.x,p1.y);
                if(pointSet.contains(p3) && pointSet.contains(p4)){
                    int currentArea = Math.abs(p3.y-p1.y)*Math.abs(p1.x-p4.x);
                  minArea = Math.min(minArea,currentArea);
                }

            }
        }
        return minArea;
    }

    static class Point{
        int x;
        int y;
        public Point(int x,int y){
            this.x=x;
            this.y=y;
        }

        public static Point of(int x,int y){
            return new Point(x,y);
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

    public static int solve(String input){
        Set<String> set = new HashSet<>();
        int count=0;
        for (int i=0;i<input.length();i++){
            for (int j=i;j<input.length();j++){
                String subString = input.substring(i,j+1);
                char[] subStringAsArray = subString.toCharArray();
                Arrays.sort(subStringAsArray);
                String sortedWord = new String(subStringAsArray);
                if(set.contains(sortedWord)){
                    count++;
                }else{
                    set.add(sortedWord);

                }

            }
        }
        return count;
    }

    //quick brown fox
    public static int solve2(String text,String[] words){
        Set<String> wordSet = new HashSet<>();
        for (String word:words){
            wordSet.add(word);
        }

       return solve2(text,0,text.length()-1,wordSet);
    }

    private static int solve2(String text, int start, int end, Set<String> wordSet) {
        if(wordSet.contains(text.substring(start,end+1))){
            return 0;
        }

        int ans = Integer.MAX_VALUE;
        for (int i=start;i<=end;i++){
            if(wordSet.contains(text.substring(start,i+1))){
                ans=Math.min(ans,1+solve2(text,i+1,end,wordSet));
            }
        }
        return ans;
    }
}
