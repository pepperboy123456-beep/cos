/*
 * Solution.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package math.palindromenumber_lc9;

/**
 * @author aftabhassan
 *
 */
public class Solution {
    public static void main(String[] args) {
        Solution obj = new Solution();
        
//        System.out.println(obj.isPalindrome(1231));
//        System.out.println(obj.isPalindrome(12321));
        System.out.println(obj.isPalindrome(10));
    }
    
    public boolean isPalindrome(int x) {
        if (x<0 || (x!=0 && x%10==0)) return false;
        int rev = 0;
        while (x>rev){
            rev = rev*10 + x%10;
            x = x/10;
        }
        return (x==rev || x==rev/10);
    }
}
