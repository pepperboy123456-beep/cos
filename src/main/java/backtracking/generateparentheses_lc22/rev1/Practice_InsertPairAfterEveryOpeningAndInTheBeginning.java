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

/**
 * @author aftabhassan
 *
 */
public class Practice_InsertPairAfterEveryOpeningAndInTheBeginning {
    public static void main(String[] args) {
        
        Practice_InsertPairAfterEveryOpeningAndInTheBeginning obj = new Practice_InsertPairAfterEveryOpeningAndInTheBeginning();
        
        System.out.println(obj.generateParenthesis(3));
    }
    
    public List<String> generateParenthesis(int n) {
        HashSet<String> outputHashSet = new HashSet<>();
        outputHashSet.addAll(generateParenthesisHelper(n));
        
        List<String> output = new ArrayList<>();
        output.addAll(outputHashSet);
        return output;
    }
    
    public List<String> generateParenthesisHelper(int n) {
        if(n == 0)
        {
            List<String> output = new ArrayList<>();
            output.add("");
            return output; 
        }
                    
        List<String> output = generateParenthesisHelper(n-1);
        List<String> outputHere = new ArrayList<>();
        for(int i = 0;i <output.size();i++)
        {
            String here = output.get(i);
            
            for(int j = 0;j<here.length();j++)
            {
                if(here.charAt(j) == '(')
                    outputHere.add(here.substring(0, j+1) + "()" + here.substring(j+1, here.length()));
            }
            outputHere.add("()" + here);
        }
        return outputHere;
    }
}
