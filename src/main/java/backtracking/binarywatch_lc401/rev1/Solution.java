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
package backtracking.binarywatch_lc401.rev1;

import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;

/**
 * @author aftabhassan
 *
 */
public class Solution {
    public static void main(String[] args) {
        Solution obj = new Solution();
        
        System.out.println(obj.readBinaryWatch(2));
    }
    
    public List<String> readBinaryWatch(int num) {
        
        List<String> output = new ArrayList<>();
    
        for(int i = 0;i<12;i++)
        {
            for(int j = 0;j<60;j++)
            {
                if((Integer.bitCount(i) + Integer.bitCount(j)) == num)
                    output.add(String.format("%s:%s", i, new DecimalFormat("00").format(j)));
            }
        }
        
        return output;
    }
        
}
