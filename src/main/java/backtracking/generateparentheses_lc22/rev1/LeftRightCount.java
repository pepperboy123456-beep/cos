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
public class LeftRightCount {
    public static void main(String[] args) {
        
        LeftRightCount obj = new LeftRightCount();
        
        System.out.println(obj.generateParenthesis(2));
    }
    
    public List<String> generateParenthesis( int n ) {
        
        List<String> listOutput = new ArrayList<>();
        
        char[] temp = new char[2*n];
        generateParenthesisHelper(0, n, 0, temp, listOutput);
        
        return listOutput;
    }
    
    public  void generateParenthesisHelper( int runningCount, int remainingLeftCount, int i, char[] temp, List<String> output) {
        
        if(remainingLeftCount == 0 && runningCount == 0)
        {
            output.add(String.valueOf(temp));
        }
        
        if( remainingLeftCount > 0 )
        {
            temp[i] = '(';
            generateParenthesisHelper(runningCount+1, remainingLeftCount-1, i+1, temp, output);
        }
        
        if(runningCount > 0)
        {
            temp[i] = ')';
            generateParenthesisHelper(runningCount-1, remainingLeftCount, i+1, temp, output);
        }
       
    }
}
