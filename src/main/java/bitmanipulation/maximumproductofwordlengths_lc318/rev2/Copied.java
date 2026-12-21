/*
 * Copied.java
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
public class Copied {
    public static void main( String[] args ) {
        String[] words = {"eae","ea","aaf","bda","fcf","dc","ac","ce","cefde","dabae"};
        
        Copied obj = new Copied();
        System.out.println( obj.maxProduct( words ) );
    }
    
    public int maxProduct(String[] words)
    {
        if (words == null || words.length == 0)
                return 0;
        int len = words.length;
        int[] value = new int[len];
        for (int i = 0; i < len; i++)
        {
                String tmp = words[i];
                value[i] = 0;
                for (int j = 0; j < tmp.length(); j++)
                {
                        value[i] |= 1 << (tmp.charAt(j) - 'a');
                }
        }
        int maxProduct = 0;
        for (int i = 0; i < len; i++)
        {
            for (int j = i + 1; j < len; j++)
            {
                    if ((value[i] & value[j]) == 0 && (words[i].length() * words[j].length() > maxProduct))
                            maxProduct = words[i].length() * words[j].length();
            }    
        }
        
        return maxProduct;
    }
}
