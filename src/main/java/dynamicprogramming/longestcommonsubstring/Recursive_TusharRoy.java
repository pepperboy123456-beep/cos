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
package dynamicprogramming.longestcommonsubstring;

/**
 * @author aftabhassan
 *
 */
public class Recursive_TusharRoy {
    public static void main(String[] args) {
        Recursive_TusharRoy obj = new Recursive_TusharRoy();
        
        char[] str1 = "aftxaf".toCharArray();
        char[] str2 = "aftyaf".toCharArray();
        
        System.out.println(obj.longestCommonSubstringRec(str1, str2,str1.length-1, str2.length-1,false));
    }
    
    /**
     * Recursive way of calculating lcs
     */
    public int longestCommonSubstringRec(char str1[], char str2[], int pos1, int pos2, boolean checkEqual){
        if(pos1 == -1 || pos2 == -1)
        {
            return 0;
        }
        if(checkEqual)
        {
            if(str1[pos1] == str2[pos2])
            {
                return 1 + longestCommonSubstringRec(str1, str2, pos1-1, pos2-1, true);
            }
            else
            {
                return 0;
            }
        }
        int r1 = 0;
        if(str1[pos1] == str2[pos2])
        {
            r1 = 1 + longestCommonSubstringRec(str1, str2, pos1-1, pos2-1, true);
        }
        return Math.max(r1,Math.max(longestCommonSubstringRec(str1, str2, pos1-1, pos2, false), longestCommonSubstringRec(str1, str2, pos1, pos2-1,false)));
    }   
}
