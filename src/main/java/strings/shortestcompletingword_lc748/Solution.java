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
package strings.shortestcompletingword_lc748;

import java.util.Arrays;

/**
 * @author aftabhassan
 *
 */
public class Solution {
    public static void main(String[] args) {
        Solution obj = new Solution();
        
        String licensePlate = "1s3 PSt";
        String[] words = {"step", "steps", "stripe", "stepple"};
        
//        String licensePlate = "1s3 456";
//        String[] words = {"looks", "pest", "stew", "show"};
        
        System.out.println(obj.shortestCompletingWord(licensePlate, words));
    }
    
    public String shortestCompletingWord(String licensePlate, String[] words) {
        String license = "";
        for(int i = 0;i<licensePlate.length();i++)
        {
            if((licensePlate.charAt(i) >= 'a' && licensePlate.charAt(i) <= 'z') || 
                    (licensePlate.charAt(i) >= 'A' && licensePlate.charAt(i) <= 'Z'))
                license += Character.toLowerCase(licensePlate.charAt(i));
        }
        char[] licenseArr = license.toCharArray();
        Arrays.sort(licenseArr);
        
        String output = null;
        for(int i = 0;i<words.length;i++)
        {
            String str = words[i];
            char[] arr = str.toCharArray();
            Arrays.sort(arr);
            
            int j = 0; 
            int k = 0;
            while(j < arr.length)
            {
                if(arr[j] == licenseArr[k])
                {
                    j++;
                    k++;
                }                    
                else
                {
                    j++;
                }
                
                if(k == licenseArr.length)
                {
                    if(output == null || str.length() < output.length() )
                    {
                        output = str;                        
                    }                
                    break;
                }                                    
            }            
        }
        
        return output;
    }
}
