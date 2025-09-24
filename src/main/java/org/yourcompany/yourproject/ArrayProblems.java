/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package org.yourcompany.yourproject;

/**
 *
 * @author 99
 */
public class ArrayProblems {

    public static void main(String[] args) {
        //System.out.println("Hello World!");

        // Max Consecutive Ones code
        /* 
        MaxConsecutiveOnes obj = new MaxConsecutiveOnes();
        //System.out.println(obj.test());
        int[] arr = {1,1,0,1,1,1};
        System.out.println("No. of Max Consecutive Ones : " + obj.findMaxConsecutiveOnes(arr));
        */

        // Even No of Digits code
        /*
        EvenNoOfDigits obj = new EvenNoOfDigits();
        int[] arr = {12,345,2,6,7896};
        System.out.println("No of Even Numbers : " + obj.findNumbers(arr));
        */
        // Squares of Sorted Array code
      /*  
        SquaresOfSortedArray obj = new SquaresOfSortedArray();
        int[] arr = {-4,-1,0,3,10};
        int[] result = obj.sortedSquares(arr);
        System.out.print("Sorted Squares Array : ");
        for (int num : result) {
            System.out.print(num + " ");    
        }
        */
        // Duplicate Zeroes code
        DuplicateZeroes obj = new DuplicateZeroes();
        int[] arr = {1,0,2,3,0,4,5,0};
        obj.duplicateZeros(arr);
    }

}