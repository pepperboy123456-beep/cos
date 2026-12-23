/*
 * LeetCodeFormatter.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package tools.leetcodeformatter;

import java.util.regex.Pattern;

/**
 * @author aftabhassan
 *
 */
public class AALeetCodeFormatter {
    public static void main( String[] args ) {
        AALeetCodeFormatter obj = new AALeetCodeFormatter();
        obj.formatter();
    }
    
    public void formatter()
    {
        String string = "560. Subarray Sum Equals K";
                
        String[] parts = string.split(Pattern.quote("."));
        String qNo = parts[0];
        char[] qName = parts[1].toCharArray();
        
        
        for(int i = 0;i<qName.length;i++)
        {
            if(qName[i] == ' ')
                qName[i+1] = Character.toUpperCase(qName[i+1]);  
        }
        
        String qNameString = String.copyValueOf( qName );
        qNameString = qNameString.replaceAll("\\s","");
        System.out.println( qNameString + "_LC" + qNo);
    }
}
