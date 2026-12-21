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
package bitmanipulation.maximumproductofwordlengths_lc318.rev2;

/**
 * @author aftabhassan
 *
 */
public class Solution {
    public static void main( String[] args ) {
        String[] words = {"eae","ea","aaf","bda","fcf","dc","ac","ce","cefde","dabae"};
        
        Solution obj = new Solution();
        System.out.println( obj.maxProduct( words ) );
    }
    
    public int maxProduct(String[] words) {
        
        int[] presence = new int[words.length];
        for (int i = 0;i<words.length;i++)
        {
            for(int j = 0;j<words[i].length();j++)
            {
                presence[i] |= ( 1<< (words[i].charAt( j )-'a') );
            }
        }
        
        int maxProduct = 0;
        for(int i = 0;i<words.length;i++)
        {
            for(int j = i+1;j<words.length;j++)
            {
                if( ((presence[i] & presence[j]) == 0)  && ( (words[i].length() * words[j].length()) > maxProduct) )
                    maxProduct = words[i].length() * words[j].length();
            }
        }
        
        return maxProduct;
    }
}
