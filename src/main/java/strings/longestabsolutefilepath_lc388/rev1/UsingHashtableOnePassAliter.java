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
public class UsingHashtableOnePassAliter {
    public static void main( String[] args ) {
        UsingHashtableOnePassAliter obj = new UsingHashtableOnePassAliter();
        
        String input = "dir\n\tsubdir1\n\tsubdir2\n\t\tfile.ext";
        System.out.println( obj.lengthLongestPath( input ) );
    }
    
    //dir\n\tsubdir1\n\tsubdir2\n\t\tfile.ext
    public int lengthLongestPath(String input) 
    {
        int max = 0;
        boolean isDirectory = true;
        int level = 0;
        Hashtable<Integer, Integer> lengthOfRootFolderPerLevelTable = new Hashtable<>();
        int fileOrFolderLength = 0;
        
//        input += "\n";
        for(int i = 0;i<input.length();i++)
        {
            char c = input.charAt(i);
            
            if(c == '\n')
            {
                // process previous first
                /*
                 *  don't need to do -level here, because I am incrementing fileOrFolderLength only for
                 *  alphanumberic. That is tabs won't be considered in the fileOrFolderLength, unlike
                 *  the Solution.java implementation
                 */
                if(isDirectory == true)
                    lengthOfRootFolderPerLevelTable.put(level, lengthOfRootFolderPerLevelTable.containsKey(level-1)?lengthOfRootFolderPerLevelTable.get(level-1)+fileOrFolderLength+1:fileOrFolderLength+1);
                else
                    max = Math.max(max, level==0?fileOrFolderLength:lengthOfRootFolderPerLevelTable.get(level-1)+fileOrFolderLength);
                
                fileOrFolderLength = 0;
                level = 0;
                isDirectory = true;
            }
            else if(c == '\t')
            {
                level++;
            }
            else if(c == '.')
            {
                fileOrFolderLength++;
                isDirectory = false;
            }
            else
            {
                fileOrFolderLength++;
            }
        }
        
        if(isDirectory == false)
            max = Math.max(max, level==0?fileOrFolderLength:lengthOfRootFolderPerLevelTable.get(level-1)+fileOrFolderLength);
        
        return max;
    }
}
