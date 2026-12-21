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

/**
 * @author aftabhassan
 *
 */
public class CopiedSuperOptimized {
    public static void main( String[] args ) {
        CopiedSuperOptimized obj = new CopiedSuperOptimized();
        
        /*
         * dir
               subdir1
               subdir2
                   file.ext
         */
        String input = "dir\n\tsubdir1\n\tsubdir2\n\t\tfile.ext";
        System.out.println( obj.lengthLongestPath( input ) );
    }
    
    //dir\n\tsubdir1\n\tsubdir2\n\t\tfile.ext
    public int lengthLongestPath(String input)
    {
        String[] paths = input.split("\n");
        int[] stack = new int[paths.length+1];
        int maxLen = 0;
        for(String s:paths)
        {
            int lev = s.lastIndexOf("\t")+1;
            stack[lev+1] = stack[lev]+s.length()-lev+1;
           
            if(s.contains("."))
                maxLen = Math.max(maxLen, stack[lev+1]-1);
        }
        return maxLen;
    }
}
