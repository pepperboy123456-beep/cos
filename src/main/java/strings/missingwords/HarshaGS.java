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

/**
 * @author aftabhassan
 *
 */
public class HarshaGS {
    

    public static void main(String[] args) {
        HarshaGS obj = new HarshaGS();
        
        String original = "I like cheese";
        String blackList = "like";
        System.out.println(obj.missingWords(original, blackList));
    }
    
    public String[] missingWords(String original, String blackList) {
        
        if(original == null || blackList == null)
            return new String[0];
        
        String output = original.replaceAll(blackList, "");
        output = output.replaceAll("  ", " ");
        
        ArrayList<String> outputSet = new ArrayList<>();
        String[] arr = output.split(" ");    
        for ( String word : arr)
        {
            outputSet.add(word);
        }
        
        String[] finalOutput = new String[outputSet.size()];
        int i = 0;
        for(String word : outputSet)
        {
            System.out.println(word);
            finalOutput[i++] = word;
        }
                
        return finalOutput;
    }

}
