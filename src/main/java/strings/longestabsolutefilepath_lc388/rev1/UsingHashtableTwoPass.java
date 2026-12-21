/*
 * UsingHashtable.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package strings.longestabsolutefilepath_lc388.rev1;

import java.util.Hashtable;

/**
 * @author aftabhassan
 *
 */
public class UsingHashtableTwoPass {
    public static void main( String[] args ) {
        UsingHashtableTwoPass obj = new UsingHashtableTwoPass();
        
        String input = "dir\n\tsubdir1\n\tsubdir2\n\t\tfile.ext";
        System.out.println( obj.lengthLongestPath( input ) );
    }
    
    //dir\n\tsubdir1\n\tsubdir2\n\t\tfile.ext
    public int lengthLongestPath(String input) 
    {
        int max = 0;
        Hashtable<Integer, Integer> lengthOfRootFolderPerLevelTable = new Hashtable<>();
        
        for(String s : input.split("\n"))
        {
            int level = s.lastIndexOf("\t")+1;
            
            if(s.contains("."))
            {
                max = Math.max(max, (lengthOfRootFolderPerLevelTable.containsKey(level-1))?lengthOfRootFolderPerLevelTable.get(level-1)+s.length()-level:s.length());
            }
            
            else
            {
                if(level == 0)
                    lengthOfRootFolderPerLevelTable.put(level, s.length()+1);
                else
                {
                    lengthOfRootFolderPerLevelTable.put(level, lengthOfRootFolderPerLevelTable.get(level-1)+s.length()-level+1);
                }
            }                      
        }
        
        return max;
    }
}
