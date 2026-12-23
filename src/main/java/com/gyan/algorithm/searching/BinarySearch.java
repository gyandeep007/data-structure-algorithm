package com.gyan.algorithm.searching;

public class BinarySearch {
    // pro
    // program to find the minimum difference element in a sorted array
    public static int solve(int[] arr,int key){
        int start = 0;
        int end = arr.length-1;
        int floor = 0;
        int ceil =  0;
         while (start <= end){
            int mid = (start+end)/2;

            if(arr[mid] == key){
                return 0;
            }else if(arr[mid] < key){
                floor = arr[mid];
                start = mid+1;
            }else{
                ceil = arr[mid];
                end = mid-1;
            }
        }
        System.out.println("Ceil ="+ceil);
        System.out.println("floort = "+floor);
        int left = Math.abs(key - floor);
        int right = Math.abs(key - ceil);
        System.out.println(left+"-"+right);
        return left > right ? right : left;
    }

    //find maximum element in biotonic array
    public static int solve1(int[] arr){
        int start = 0;
        int end =arr.length-1;

        while (start <= end){
            int mid = (start+end)/2;

            if(arr[mid]>arr[mid-1] && arr[mid] > arr[mid+1]){
                return arr[mid];
            }else if(arr[mid] > arr[start]){
                start = mid+1;
            }else{
                end = mid-1;
            }

        }
        return -1;

    }

    // search in row wise and column wise sorted matrix
    public static String solve2(int[][] arr,int key){
        int row= 0,column= arr.length-1;
        String result = "";
        while (row < arr.length && column>=0){
            if(key == arr[row][column]){
                return result+row+","+column;
            }else if(key < arr[row][column]){
                column = column-1;
            }else{
                row=row+1;
            }
        }
        while (row < arr.length){
            if(key == arr[row][0]){
               return result+row+","+0;
            }
            row++;
        }
        while (column >= 0){
            if(key == arr[0][column]){
                return result+0+","+column;
            }
            column--;
        }
        return "not found";
    }


}
