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

import java.util.Stack;

/**
 * @author aftabhassan
 *
 */
public class UsingStackTwoPass {
    public static void main( String[] args ) {
        UsingStackTwoPass obj = new UsingStackTwoPass();
        
        /*
         * dir
               subdir1
               subdir2
                   file.ext
         */
        String input = "dir\n\tsubdir1\n\t\tfile1.ext\n\t\tsubsubdir1\n\tsubdir2\n\t\tsubsubdir2\n\t\t\tfile2.ext";
        System.out.println( obj.lengthLongestPath( input ) );
    }
    
    //dir\n\tsubdir1\n\tsubdir2\n\t\tfile.ext
    public int lengthLongestPath(String input)
    {
        int max = 0;
        Stack<Integer> stack = new Stack<>();
        
        for(String s : input.split("\n"))
        {
            /* 
             * +1 because if string does not contain tab, then it gives -1, but you want it to be level 0
             * And so, if it contains one tab, you want it to be level 1 
             * */
            int level = s.lastIndexOf("\t") + 1;
            
            // -1 because even for level 0 : we have an entry in the stack
            /*
             * >= and not just ==
             * because the input doesn't just go like
             * --
             *  -- 
             *  --
             *   --
             *     ---
             *       ---
             * It could very well be jumbled, that is,
             * The input at current line might be at a lower level that the input in the previous line,
             * whereas, == assumes inputs in subsequent lines, to be, either in the same level or higher
             * 
             * Remember : It is okay to pop, because the next line will only depend on the current line,
             * that is, only parent to child relationship matters
             */
            while(stack.size()>0 && stack.size()-1>=level)
                stack.pop();
            if(!s.contains("."))
            {
                /*
                 * stack.peek()+s.length()-level+1
                 * 
                 * stack.peek() : last folder : like dir/
                 * s.length()   : dir/\tsubdir1
                 * -level       : cuz you have to remove the \t, so dir/subdir1
                 * +1           : dir/subdir1/ 
                 */
                int lengthOfRootFolder = (stack.size()==0)?(0+s.length()-level+1):(stack.peek()+s.length()-level+1);
                stack.push(lengthOfRootFolder);
            }
            else
            {
                /*
                 *  There is no +1 here, because . files are regarded as
                 *  dir/subdir2/file.ext, and not,
                 *  dir/subdir2/file.ext/
                 *  
                 *  Also, that check is necessary for inputs like a.txt in the first line
                 */
                max = Math.max(max, stack.size()==0?(0+s.length()-level):(stack.peek()+s.length()-level));
            }
        }
        
        return max;
    }
}
