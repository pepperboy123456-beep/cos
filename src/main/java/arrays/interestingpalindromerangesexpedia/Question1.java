/*
 * Question1.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package arrays.interestingpalindromerangesexpedia;

import java.util.ArrayList;
import java.util.Arrays;

/**
 * @author aftabhassan
 *
 */
public class Question1 {
    
    public static void main(String[] args) {
        Question1 obj = new Question1();
        
        System.out.println(obj.countInterestingSubRanges(1, 7));
        System.out.println(obj.countInterestingSubRanges(87, 88));
        System.out.println(obj.countInterestingSubRanges(1, 2));
        System.out.println(obj.countInterestingSubRanges(1, 100));
    }
    
    public int countInterestingSubRanges(int l, int r)
    {
        int count = 0;
        
        ArrayList<Integer> palindromes = new ArrayList<>();
        for(int i = l;i<=r;i++)
        {
            if(isPalindrome(i))
                palindromes.add(i);
        }

        int[] palindromesArray = new int[palindromes.size()];
        for(int i = 0;i<palindromes.size();i++)
            palindromesArray[i] = palindromes.get(i);
        for(int l1 = l;l1<=r;l1++)
        {
            for(int r1=l1;r1<=r;r1++)
            {
                int countPalindromes = 0;
                
                // index of number equal to, or just higher than l1
                int low = Arrays.binarySearch(palindromesArray, l1);
                
                // index of number equal to, or just lower than r1
                int high = Arrays.binarySearch(palindromesArray, r1);
                
                countPalindromes += (high-low+1);                
                if( (countPalindromes % 2) == 0)
                    count++;
            }
        }
        return count;
    }
    
    public boolean isPalindrome(int n)
    {
        String str = String.valueOf(n);
        int low = 0;
        int high = str.length()-1;
        
        while(low < high)
        {
            if(str.charAt(low) != str.charAt(high))
                return false;
            low++;
            high--;
        }
        return true;
    }
    
    public int getIndexEqualToOrJustHigherThanKey(int[] a, int key)
    {
        for(int i = 0;i<a.length;i++)
        {
            if(a[i] >= key)
                return i;
        }
        return 0;
    }
    
    public int getIndexEqualToOrJustLowerThanKey(int[] a, int key)
    {
        for(int i = a.length-1; i>=0 ;i--)
        {
            if(a[i] <= key)
                return i;
        }
        return a.length-1;
    }
}
