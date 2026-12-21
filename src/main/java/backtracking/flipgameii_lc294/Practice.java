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
package backtracking.flipgameii_lc294;

/**
 * @author aftabhassan
 *
 */
public class Practice {
    public static void main(String[] args) {
        Practice obj = new Practice();
        
        System.out.println(obj.canWin("++++"));
    }
    
    public boolean canWin(String s) {
        if(s == null || s.length() < 2)
            return false;
        
        return canWin(s.toCharArray(), 0, 0);
    }
   
    public boolean canWin(char[] s, int start, int turn) {
        if(turn == 1 && isWinningState(s))
            return true;
        
        for(int i = start;i<s.length-1;i++)
        {
            if(s[i] == '+' && s[i+1] == '+')
            {
                s[i] = '-';
                s[i+1] = '-';
                
                boolean result = canWin(s, i+1, turn^1);
                if(result)
                    return true;
                
                s[i] = '+';
                s[i+1] = '+';
            }
        }
        return false;
    }
    
    public boolean isWinningState(char[] s)
    {
        for(int i = 0;i<s.length-1;i++)
        {
            if(s[i] == '+' && s[i+1] == '+')
                return false;
        }
        return true;
    }
}
