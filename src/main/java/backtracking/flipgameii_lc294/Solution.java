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
public class Solution {
    public static void main(String[] args) {
        Solution obj = new Solution();
        
        System.out.println(obj.canWin("++++"));
    }
    
    public boolean canWin(String s) {
        return canWin(s.toCharArray(), 0, 0);
    }
    
    public boolean canWin(char[] str, int turn, int j) {
         
        if(!canProceed(str) && (turn%2 == 0))
            return false;
        
        if(!canProceed(str) && (turn%2 == 1))
            return true;
        
        boolean ret = true;//actually opponent plater's turn's initialization, going to &
        if(turn %2 == 0)
            ret = false;//actually my turn's initialization, going to |
        for(int i = 0;i<str.length-1;i++)
        {
            if(str[i] == '+' && str[i+1] == '+')
            {
                str[i] = '-';str[i+1] = '-';
                boolean rec = canWin(str, turn+1, j+2);
                str[i] = '+';str[i+1] = '+';//backtrack
                
                /* my turn, and I'm guaranteed to win - I won, just return back ; if I find one way, that's enough */
                if(turn %2 == 0 && rec == true)
                    return true;
                
                /* my turn, and I'm guaranteed to lose */
                if(turn %2 == 0 && rec == false)
                    ret |= rec;//keep trying for another way to beat the opponent
                    
                /* opponent's turn, and I'm guaranteed to win */
                if(turn %2 == 1 && rec == true)
                    ret &= rec;//opponents keeps trying for a way to beat me, all ways have to end up in me winning
                    
                /* opponent's turn, and I'm guaranteed to lose - I already lost, no need for the opponent to try other options to beat me */
                if(turn %2 == 1 && rec == false)
                    return false;
            }
        }
        
        return ret;
    }
    
    boolean canProceed( char[] str )
    {
        for(int i = 0;i<str.length-1;i++)
        {
            if(str[i] == '+' && str[i+1] == '+')
                return true;
        }
        return false;
    }
}
