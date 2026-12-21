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
import java.util.List;

/**
 * @author aftabhassan
 *
 */
public class Practice_KeepingCount {
    public static void main(String[] args) {
        
        Practice_KeepingCount obj = new Practice_KeepingCount();
        
        System.out.println(obj.generateParenthesis(3));
    }
    
    public List<String> generateParenthesis(int n) {
        List<String> output = new ArrayList<>();
                        
        generateParenthesis(n, 0, 0, output, new char[n*2], 0);
        
        return output;
    }
    
    public void generateParenthesis(int n, int leftCount, int rightCount, List<String> output, char[] outputHere, int i) {
        if(leftCount == n && rightCount == n)
            output.add(String.valueOf(outputHere));
        
        if(leftCount < n)
        {
            outputHere[i] = '(';
            generateParenthesis(n, leftCount+1, rightCount, output, outputHere, i+1);
        }
        
        if(rightCount < leftCount)
        {
            outputHere[i] = ')';
            generateParenthesis(n, leftCount, rightCount+1, output, outputHere, i+1);
        }
    }
}
