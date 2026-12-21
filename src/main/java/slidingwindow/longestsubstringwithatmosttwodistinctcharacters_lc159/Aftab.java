/*
 * Aftab.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package slidingwindow.longestsubstringwithatmosttwodistinctcharacters_lc159;

import java.util.HashSet;
import java.util.Set;

/**
 * @author aftabhassan
 *
 */
public class Aftab {
    public static void main(String[] args) {
        
        Aftab obj = new Aftab();
        
        System.out.println(obj.lengthOfLongestSubstringTwoDistinct("aa"));
    }
    
    public int lengthOfLongestSubstringTwoDistinct(String s) {
        
        return lengthOfLongestSubstringTwoDistinct(s, 2);
    }
    
    public int lengthOfLongestSubstringTwoDistinct(String s, int k) {
        
        if(s == null || s.length() == 0 || k == 0)
            return 0;
        
        Set<Character> distinctSet = new HashSet<>();
        String maxLongest = "";
        String localLongest = "";
        int start = 0;
        
        for(int i = 0;i<s.length();i++)
        {
            //==2 but repetition
            if(distinctSet.size() == k && distinctSet.contains(s.charAt(i)))
                distinctSet.add(s.charAt(i));
            
            //<2 blindly add
            else if(distinctSet.size() < k)
                distinctSet.add(s.charAt(i));
            
            //>2 need to triage and slide
            else
            {                
                distinctSet.add(s.charAt(i));
                
                Set<Character> tempSet = new HashSet<>();
                tempSet.add(s.charAt(i));
                start = i;
                while(tempSet.size() <=k)
                {
                    tempSet.add(s.charAt(start--));
                }
                
                tempSet.remove(s.charAt(++start));
                distinctSet.clear();
                distinctSet.addAll(tempSet);
                start++;
            }
            
            localLongest = s.substring(start, i+1);//don't want i to be included
            maxLongest = (localLongest.length() > maxLongest.length())?localLongest:maxLongest;
        }
        
        if(distinctSet.contains(s.charAt(s.length()-1)))
        {
            localLongest = s.substring(start, s.length());//don't want i to be included
            maxLongest = (localLongest.length() > maxLongest.length())?localLongest:maxLongest;
        }
        
        return maxLongest.length();
    }
}
