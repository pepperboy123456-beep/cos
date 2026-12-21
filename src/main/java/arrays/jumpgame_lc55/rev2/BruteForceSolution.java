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
public class BruteForceSolution {
    public static void main( String[] args ) {
        BruteForceSolution obj = new BruteForceSolution();
        
        int[] a = {2, 0, 0};
        System.out.println( obj.canJump( a, 0 ) );
    }
    
//    [2,3,1,1,4]
    public boolean canJump(int[] a, int i)
    {
        if(i == a.length-1)
            return true;
        
        if(i >= a.length)
            return false;
             
        boolean ret = true;
        for(int j = 1;j<=a[i];j++)
        {
            ret = canJump( a, i + j );
            if(ret == true)
                return true;
        }
        return false;
    }
}
