/*
 * Harsha.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package strings.missingwords;

import java.util.ArrayList;
import java.util.HashSet;

/**
 * @author aftabhassan
 *
 */
public class HarshaGS3 {
    

    public static void main(String[] args) {
        HarshaGS3 obj = new HarshaGS3();
        
        String original = "I like cheese";
        String blackList = "";
        System.out.println(obj.missingWords(original, blackList));
        System.out.println("hello");
    }
    
    public String[] missingWords(String original, String blackList) {
        
        if(original == null || blackList == null)
            return new String[0];
        
        ArrayList<String> outputSet = new ArrayList<>();

        HashSet<String> blackListSet = new HashSet<>();
        String[] arr = blackList.split(" ");    
        for ( String blackListWord : arr) {

              blackListSet.add(blackListWord);
         }

        String[] originalArr = original.split(" ");    
        for ( String originalWord : originalArr) {
            if(!blackList.contains(originalWord))
            {
                outputSet.add(originalWord);
            }
         }
        
        String[] output = new String[outputSet.size()];
        int i = 0;
        for(String word : outputSet)
        {
            output[i++] = word;
        }
            
        return output;
    }

}
