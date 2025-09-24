/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package org.yourcompany.yourproject;


/*class MaxConsecutiveOnes {
public String test() {
        return "MaxConsecutiveOnes class, test method called";
    }
}*/
class MaxConsecutiveOnes {
    public int findMaxConsecutiveOnes(int[] nums) {
        System.out.println("hello");
        int maxCount = 0;
        int currentCount = 0;
        for (int num : nums) {
            if (num == 1) {
                currentCount++;
                maxCount = Math.max(maxCount, currentCount);
            } else {
                currentCount = 0;
            }
        }    return maxCount;
    }
}