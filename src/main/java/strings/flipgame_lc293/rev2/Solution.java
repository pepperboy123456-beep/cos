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
package strings.flipgame_lc293.rev2;

import java.util.ArrayList;
import java.util.List;

/**
 * @author aftabhassan
 *
 */
public class Solution {
    public static void main(String[] args) {
        Solution obj = new Solution();
        
        System.out.println(obj.generatePossibleNextMoves("++++"));
    }
    
    public List<String> generatePossibleNextMoves(String s) {
        
        List<String> output = new ArrayList<>();
        
        for(int i = 0;i<s.length()-1;i++)
        {
            if(s.charAt(i) == '+' && s.charAt(i+1) == '+')
            {
                output.add(s.substring(0, i) +"--" + s.substring(i+2, s.length()));
            }
        }
        
        return output;
    }
}
