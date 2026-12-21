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
package backtracking.strobogrammaticnumberii_lc247;

import java.util.ArrayList;
import java.util.List;

/**
 * @author aftabhassan
 *
 */
public class Solution {
    public static void main(String[] args) {
        
        Solution obj = new Solution();
                
        System.out.println(obj.findStrobogrammatic(4));
    }
    
    public List<String> findStrobogrammatic(int n)
    {
        return findStrobogrammatic(n, n);
    }
        
    public List<String> findStrobogrammatic(int n, int m)
    {
        if(n == 0)
        {
            List<String> ret = new ArrayList<>();
            ret.add("");
            return ret;
        }
        
        if(n == 1)
        {
            List<String> ret = new ArrayList<>();
            ret.add("1");
            ret.add("0");
            ret.add("8");
            return ret;
        }
        else
        {
            List<String> rec = findStrobogrammatic(n-2, m);
            List<String> ret = new ArrayList<>();
            for(int i= 0;i<rec.size();i++)
            {
                String s = rec.get(i);
                ret.add("6" + s + "9" );
                ret.add("9" + s + "6" );
                ret.add("1" + s + "1" );
                ret.add("8" + s + "8" );
                
                if(n != m)
                    ret.add("0" + s + "0" );
            }
            return ret;
        }
    }
}
