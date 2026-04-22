package U4T19;

import java.util.ArrayList;

public class Algorithm2DArrays {
    public static int sumForRow(int[][] arr, int row)  {
        int sum = 0;
        for (int num : arr[row]) {
            sum += num;
        }
        return sum;
    }


    public static int sumForColumn(int[][] arr, int col) {
        int sum = 0;
        for (int[] nums : arr) {
            for (int i = 0; i < nums.length; i++) {
                if ( i == col) {
                    sum += nums[i];
                }
            }
        }
        return sum;
    }

    public static int replaceEvensWithZero(int[][] arr) {
        int count = 0;
        for (int i =0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                if (arr[i][j] % 2 == 0 ) {
                    arr[i][j] = 0;
                    count++;
                }
            }
        }
        return count;
    }
    public static ArrayList<String> findStringsOfLength(String[][] wordChart, int len) {
        ArrayList<String> l = new ArrayList<>();
        for (int i = 0; i < wordChart.length; i++) {
            for (int j =0; j < wordChart[i].length; j++) {
                if (wordChart[i][j].length() == len) {
                    l.add(wordChart[i][j]);
                }
            }
        }
        return l;
    }


    public static double classAverage(Student[][] seatingChart) {
        int count = 0;
        double sum =0;
        for (int i =0; i < seatingChart.length; i++) {
            for (int j = 0; j < seatingChart[i].length; j++) {
                sum += seatingChart[i][j].getGrade();
                count++;
            }
        }
        return sum/count;
    }

    public static boolean consecutive(int[][] arr) {
        for (int i =1; i < arr.length-1; i++) {
            for (int j = 1; j < arr[i].length-1; j++) {
                if (arr[i][j] == arr[i+1][j] || arr[i][j] == arr[i-1][j] || arr[i][j] == arr[i][j+1] || arr[i][j] == arr[i][j-1]) {
                    return true;
                }
            }
        }
        return false;
    } //d

    public static boolean magicSquare(int[][] arr) {
        int rcount = 0;
        int ccount = 0;
        int dcount = 0;
        for (int j = 0; j < arr.length; j++) {
             rcount = sumForRow(arr, j);
            for (int i = 0; i < arr[j].length; i++) {
             ccount = sumForColumn(arr, j);
             if (i == j) {
                 dcount += arr[j][i];
             }
            }
        }
        if (rcount != ccount || rcount != dcount || ccount != dcount) {
            return false;
        }
        return true;
    }

}
