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
package binarysearch.guessnumberhigherorlower_lc374.rev1;

/**
 * @author aftabhassan
 *
 */
public class Solution extends GuessGame {
    
    public static void main(String[] args) {
        Solution obj = new Solution();
        
        System.out.println(obj.guessNumber(2));
    }
    
    public int guessNumber(int n) {
        
        int low = 1;
        int high = n;
        
        while(low <= high)
        {
            int check = (low +  (high-low)/2);
            
            int guess = guess(check);
            
            if( guess == 0)
                return check;
            else if( guess == -1)
                high = check-1;
            else
                low = check+1;
        }
        
        return -1;
    }
}

class GuessGame
{
    int guess(int num)
    {
        if(num == 2)
            return 0;
        else if(num > 2)
            return -1;
        return 1;
    }
}