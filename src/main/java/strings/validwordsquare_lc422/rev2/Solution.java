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
package strings.validwordsquare_lc422.rev2;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * @author aftabhassan
 *
 */
public class Solution {
    public static void main(String[] args) {
        
        //["ball","asee","lett","le"]
        List<String> words = new ArrayList<>(Arrays.asList("abcd","bnrt","crmy","dtye"));
        
        Solution obj = new Solution();
        System.out.println(obj.validWordSquare(words));
    }
    
    public boolean validWordSquare(List<String> words)
    {    
        for(int i = 0;i<words.size();i++)
        {
           for(int j = 0;j<words.get(i).length();j++)
           {
               try{
                   if(words.size()<=j || words.get(j).length()<=i || (words.get(i).charAt(j) != words.get(j).charAt(i)))
                       return false;    
               }
               catch(Exception e){
                   System.out.println(e);
               }
               
           }
        }
        
        return true;
    }
}
