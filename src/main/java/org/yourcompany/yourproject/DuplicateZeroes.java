package org.yourcompany.yourproject;
import java.util.Arrays;
public class DuplicateZeroes {
    public void duplicateZeros(int[] arr) {
    //mine 2nd
      
      int[] presetZereos = new int[arr.length];
      Arrays.fill(presetZereos, 0);
      int n = 0;
      for (int num : arr){
          if (num != 0){
                presetZereos[n] = num;
                n++;
            } else {
                n+=2;
            }
      }
      for(int num : presetZereos){
          System.out.print(num + " ");
      } 
     // System.out.println(Arrays.toString(presetZereos));
      


      //mine
      /*  int n=0;
        int[] out = new int[arr.length];

        for (int num : arr){
            if (num == 0){
             arr[n] = num;
             arr[n+1] = 0;
             n+=2;
            } else {
            arr[n] = num; 
            n++;      
            }
        }
    System.out.println(Arrays.toString(arr)); */
        


  /*      int n = arr.length;
        int possibleDups = 0;
        int last = n - 1;

        // Count the number of zeros to be duplicated
        for (int i = 0; i <= last - possibleDups; i++) {
            if (arr[i] == 0) {
                // Edge case: Check if this zero can't be duplicated
                if (i == last - possibleDups) {
                    arr[last] = 0; // Duplicate it at the end
                    last--;
                    break;
                }
                possibleDups++;
            }
        }

        // Start from the last element and duplicate zeros
        int j = last - possibleDups;
        for (int i = j; i >= 0; i--) {
            if (arr[i] == 0) {
                arr[i + possibleDups] = 0;
                possibleDups--;
                arr[i + possibleDups] = 0; // Duplicate zero
            } else {
                arr[i + possibleDups] = arr[i];
            }
        }
    */
   }
 /*      int n = arr.length;
       for (int i = 0; i < n; i++) {
           if (arr[i] == 0) {
               // Shift elements to the right
               for (int j = n - 1; j > i; j--) {
                   arr[j] = arr[j - 1];
               }
               // Duplicate the zero
               if (i + 1 < n) {
                   arr[i + 1] = 0;
                   i++; // Skip the next element as it's a duplicate
               }
           }
       }
    }*/
}