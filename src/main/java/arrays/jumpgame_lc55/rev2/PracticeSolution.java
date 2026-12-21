/*
 * Brute.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package arrays.jumpgame_lc55.rev2;

/**
 * @author aftabhassan
 *
 */
public class PracticeSolution {
    public static void main( String[] args ) {
        PracticeSolution obj = new PracticeSolution();
        
        int[] a = {2, 0, 0};
        System.out.println( obj.canJump( a ) );
    }
    
//    [2,3,1,1,4]
    public boolean canJump(int[] a)
    {
        if(a.length == 0)
            return false;
       
        int maxJump = 0;
        for(int i = 0;i<a.length;i++)
        {   
            // Aftab : Note how this if condition should be before the jump
            if(maxJump < i)
                return false;
             
            maxJump = Math.max(maxJump, i+a[i]);
        }
        return true;
    }
}
