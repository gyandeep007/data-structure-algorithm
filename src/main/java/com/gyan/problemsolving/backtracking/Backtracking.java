package com.gyan.problemsolving.backtracking;

import com.gyan.util.ArrayUtil;
import org.apache.commons.lang3.ArrayUtils;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Backtracking {

    static int[] dr = { 1, 0, 0, -1 };
    static int[] dc = { 0, -1, 1, 0 };
    static String direction = "DLRU";

    //permutation of string - recursion
    public static void solve(String input, String output, List<String> list ){
        if(input.length() == 0){
            list.add(output);
        }
        Set<Character> visited = new HashSet<>();
        for (int i = 0; i <input.length() ; i++) {
            if(!visited.contains(input.charAt(i))) {
                String temp = input.substring(0, i) + input.substring(i + 1);
                visited.add(input.charAt(i));
                solve(temp, output + input.charAt(i), list);
            }
        }
    }

    //permutation of string - backtracking
    private static void solve1(Character[] input,int i){
        if(i==input.length){
            ArrayUtil.printArray(input);
            System.out.println();
            return;
        }
        Set<Character> visited = new HashSet<>();
        for (int j = i; j <input.length ; j++) {
            if(!visited.contains(input[j])) {
                visited.add(input[j]);
                ArrayUtil.swap(input, i, j);
                solve1(input, i + 1);
                ArrayUtil.swap(input, j, i);
            }
        }
    }
    public static void solve1(String input,int i) {
        Character[] str = ArrayUtils.toObject(input.toCharArray());
        solve1(str,i);
    }

    private static int solve2(char[] input,int i,int k){
        if(k==0 || i==input.length)
            return Integer.parseInt(String.valueOf(input));
        int max = Integer.MIN_VALUE;
        for (int j = i+1; j <input.length ; j++) {
            int maxIndex = max(input,j,input.length-1,input[i]);
             if(maxIndex == -1)
                 continue;
            ArrayUtil.swap(input,i,maxIndex);
            int temp = solve2(input,i+1,k-1);
            max= Math.max(max,temp);
            ArrayUtil.swap(input,maxIndex,i);
        }
        return max;
    }

    public static int solve3(char[] input,int i,int k){
        if(k==0)
            return 0;

        int max = Integer.parseInt(String.valueOf(input));
        for (int j = i+1; j <input.length ; j++) {
            ArrayUtil.swap(input,i,j);
            max = Math.max(max,solve3(input,i+1,k-1));
            ArrayUtil.swap(input,i,j);
        }
        return max;
    }
    private static int max(char[] arr,int start,int end,char key){
        int maxIndex = -1;
        char maxSofar = key;
        for (int i = start; i <=end ; i++) {
            if(arr[i] > key && arr[i] > maxSofar) {
                maxIndex = i;
                maxSofar = arr[i];
            }
        }
        return maxIndex;
    }
    public static int solve2(int n,int k) {
       char[] input = String.valueOf(n).toCharArray();
        return solve2(input,0,k);
    }

    public static String solve3(int n,int k) {
        char[] input = String.valueOf(n).toCharArray();
        return     solve4(input,0,k);
    }
//    static void findMaximumNum(char[] str,
//                               int k)
//    {
//        // Return if no swaps left
//        if (k == 0)
//            return;
//
//        int n = str.length;
//        String max = Integer.MIN_VALUE;
//        // Consider every digit
//        for (int i = 0; i < n - 1; i++)
//        {
//            // Compare it with all digits
//            // after it
//            for (int j = i + 1; j < n; j++)
//            {
//                // if digit at position i
//                // is less than digit
//                // at position j, swap it
//                // and check for maximum
//                // number so far and recurse
//                // for remaining swaps
//                if (str[i] < str[j])
//                {
//                    // swap str[i] with
//                    // str[j]
//                    char t = str[i];
//                    str[i] = str[j];
//                    str[j] = t;
//
//                    // If current num is more
//                    // than maximum so far
//                    if (String.valueOf(str).compareTo(String.valueOf(max)) > 0)
//                        max = String.valueOf(str);
//
//                    // recurse of the other
//                    // k - 1 swaps
//                    findMaximumNum(str, k - 1);
//
//                    // Backtrack
//                    char c = str[i];
//                    str[i] = str[j];
//                    str[j] = c;
//                }
//            }
//        }
//    }

    public static String solve4(char[] input,int i,int k){
        if(k==0 || i==input.length)
            return String.valueOf(input);

        String max = String.valueOf(input);
        for (int j = i; j <input.length ; j++) {
            //find maximum in right sub array

            ArrayUtil.swap(input,i,j);
            String currentMax =   solve4(input,i+1,k-1);
            max = currentMax.compareTo(max)>0?currentMax:max;
            ArrayUtil.swap(input,j,i);
        }
        return max;
    }
    public static String solve5(char[] input,int i,int k){
        if(k==0 || i==input.length)
            return String.valueOf(input);

        String max = String.valueOf(input);
        for (int j = i+1; j <input.length ; j++) {
            //find maximum in right sub array

            int maxIndex = max(input,j,input.length-1,input[i]);
            if(maxIndex == -1 ) {
                i++;
                continue;
            }
            ArrayUtil.swap(input,i,maxIndex);
            String currentMax =   solve5(input,i+1,k-1);
            max = currentMax.compareTo(max)>0?currentMax:max;
            ArrayUtil.swap(input,maxIndex,i);
        }
        return max;
    }
    //N digit number with digits in increasing order
    public static void solve6(int n,int start,String output){

        if(n==0){
            System.out.println(output);
            return;
        }


        for (int i = start+1; i <10 ; i++) {

                solve6(n - 1, start + 1, output + i);

        }
    }
    //Rat in a maze problem
    public static void solve7(int[][] arr,int i,int j,String path,int n){

        if(i==n-1 && j==n-1){
            System.out.println(path);
            return;
        }

        arr[i][j] = 1;
        for (int k = 0; k <4 ; k++) {
            int nextRow = i+dr[k];
            int nextColumn = j+dc[k];
            if(isValid(arr,nextRow,nextColumn, n)){
                path=path+direction.charAt(k);
                solve7(arr,nextRow,nextColumn,path,n);
                path=path.substring(0,path.length()-1);
            }
        }
        arr[i][j] = 0;
    }

    public static void solve7V1(int[][] maze,int row,int column,int n,String output) {
        if(!isValid(maze,row,column,n))
            return;
        if(row==n-1 && column == n-1){
            output=output+"["+row+"-"+column+"]";
            System.out.println(output);
            return;
        }

        maze[row][column] = 1;
        output = output+"["+row+"-"+column+"] -->";
        solve7V1(maze,row-1,column,n,output);
        solve7V1(maze,row+1,column,n,output);
        solve7V1(maze,row,column-1,n,output);
        solve7V1(maze,row,column+1,n,output);
        maze[row][column] = 0;

    }

    public static boolean isValid(int[][] arr, int i, int j, int n){
        return i>=0&&
                 j>=0
                   &&i<n
                     && j<n
                       && arr[i][j] ==0;
    }

    //print all possible palindrome
    public static void solve8(String s,int i,int j,Set<String> list){
        if(i>j)
            return ;
        if(i==j || isPalindrome(s,i,j)){
            list.add(s.substring(i));

        }

        int ans = Integer.MAX_VALUE;
        for (int k = i; k <j ; k++) {
            solve8(s,i,k,list);
            solve8(s,k+1,j,list);

        }

    }

    private static boolean isPalindrome(String s,int start,int end){
        while (start<end){
            if(s.charAt(start) != s.charAt(end))
                return false;
            start++;
            end--;
        }
        return true;
    }

    public static void solve9(String str,int start,Set<String> dict,List<String> output){

        for (int i = start+1; i <=str.length() ; i++) {
            if(dict.contains(str.substring(start,i))){
                output.add(str.substring(start,i));
                solve9(str.substring(i),0,dict,output);
            }
        }
    }

    //N-queen problem
    public static boolean validPosition(int[][] chess,int row,int column,int n){
        //checking column
        for (int k = 0; k <n ; k++) {
            if(chess[row][k] == 1)
                return false;
        }
        //checking row
        for (int k = 0; k <n ; k++) {
            if(chess[k][column] == 1)
                return false;
        }

        int i=row-1;
        int j=column-1;
        while (i>=0 && j>= 0){
            if(chess[i][j]==1)
                return false;
            i--;
            j--;
        }
         i=row-1;
         j=column+1;
        while (i>=0 && j< n){
            if(chess[i][j]==1)
                return false;
            i--;
            j++;
        }
        return true;
    }
    public static void solve10(int[][] chess,int chessLength,int row,int column, int n, Set<String> output){
        if(n==0){
            System.out.println(output);
            return;
        }

        for (int i = 0; i <chessLength ; i++) {
            if(validPosition(chess,row,i,chessLength)){
                String pos = "{"+row+"-"+i+"}";
                output.add(pos);
                chess[row][i] = 1;
                solve10(chess,chessLength,row+1,0,n-1,output);
                chess[row][i] =0;
                output.remove(pos);
            }
        }
      }

     public static void solve(int i,int n,int sum,String result,List<String> output){
        if(sum>n || i>5)
            return;
        if(sum == n){
            output.add(result);
            return;
        }
        if(i+sum<=n){
            solve(i,n,i+sum,result+i+",",output);
        }
         solve(i+1,n,sum,result,output);
     }
    }


