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
package strings.longeststringsininputexpedia;

import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

/**
 * @author aftabhassan
 *
 */
public class Question2 {       
    public static void main(String[] args) throws IOException {
        Scanner stdin = new Scanner(new FileReader("/Users/aftabhassan/Documents/workspaceneon/gos/src/gos/AAT/Expedia/Questions/testfile"));
        String longestSoFar = "";
        
        ArrayList<String> localMaxStrings = new ArrayList<>();
        while(stdin.hasNextLine())
        {
          String line = stdin.nextLine();
          int max = 0;
          if(line.length() == 0)
          {
//            System.out.println(longestSoFar);
            localMaxStrings.add(longestSoFar);
            max = 0;
            longestSoFar = "";
          }
          
          else if(line.length() > max)
          {
            max = line.length();
            longestSoFar = line;
          }
        }
        
        localMaxStrings.add(longestSoFar);
//        System.out.println(longestSoFar);
        
        String[] localMaxArray = new String[localMaxStrings.size()];
        for(int i = 0;i<localMaxStrings.size();i++)
            localMaxArray[i] = localMaxStrings.get(i);
        Arrays.sort(localMaxArray, new java.util.Comparator<String>() {
            @Override
            public int compare(String s1, String s2) {
                // TODO: Argument validation (nullity, length)
                return s2.length() - s1.length();// comparision
            }
        });
        
        for(int i = 0 ;i<localMaxArray.length;i++)
            System.out.println(localMaxArray[i]);
        stdin.close();
      }
}
