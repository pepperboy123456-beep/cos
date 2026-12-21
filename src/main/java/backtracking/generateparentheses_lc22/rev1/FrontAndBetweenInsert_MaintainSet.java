/*
 * WellFormedBrackets.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package backtracking.generateparentheses_lc22.rev1;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * @author aftabhassan
 *
 */
public class FrontAndBetweenInsert_MaintainSet {
    public static void main(String[] args) {
        
        FrontAndBetweenInsert_MaintainSet obj = new FrontAndBetweenInsert_MaintainSet();
        
        System.out.println(obj.generateParenthesis(3));
    }
    
    public List<String> generateParenthesis( int n ) {
        
        Set<String> output = generateParenthesisHelper(n);
        List<String> listOutput = new ArrayList<>();
        for(String str : output)
            listOutput.add(str);
        return listOutput;
    }
    
    public Set<String> generateParenthesisHelper( int n ) {

        if(n == 0)   
        {
            Set<String> output = new HashSet<>();
            output.add("");
            return output;
        }
        
        Set<String> rec = generateParenthesisHelper(n-1);
        Set<String> ret = new HashSet<>();
        for( String brackets : rec )//O(number of parantheses at each step)
        {
            String newBrackets = "";
            for(int j = 0;j<brackets.length();j++)//O(length of parantheses)
            {
                if(brackets.charAt(j) == '(')
                {
                    newBrackets = brackets.substring(0, j+1) + "()" + brackets.substring(j+1);
                    ret.add(newBrackets);
                } 
            }
            
            newBrackets = "()" + brackets;//O(1)
            ret.add(newBrackets);
        }
        
        return ret;
    }
}
