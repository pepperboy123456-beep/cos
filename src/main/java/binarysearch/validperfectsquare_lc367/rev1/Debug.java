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
package binarysearch.validperfectsquare_lc367.rev1;

/**
 * @author aftabhassan
 *
 */
public class Debug {
    public static void main(String[] args) {
        
        Debug obj = new Debug();
        
//        for(int i = 0;i<120;i++)
//            System.out.println( obj. isPerfectSquare( i*i ) );
        
        System.out.println( obj. isPerfectSquare( 810000 ) );
//        System.out.println( obj. isPerfectSquare( 10 ) );
    }
    
    public boolean isPerfectSquare(int num) {
        // has to be 1 and not 0, because, otherwise, when num==1, you would get a divide by 0 error
        return isPerfectSquare(num, 1, num);
    }
    
    public boolean isPerfectSquare(int num, long low, long high) {
        if(low > high)
            return false;
        
        // this has to be long, double does not help because that will skip over some integer numbers
        // eg num == 9,
        // so (1+9)/2 == 5, Since 5*5 > 9, so fun(1, 4)
        // so (1+4)/2 == 2.5, Since 2.5*2.5 < 9, so fun(3.5, 4) 
        // So, it basically skips everything from 2.5 to 3.5, and so, 3 gets skipped
        // ---
        // Should actually be,
        // eg num == 9,
        // so (1+9)/2 == 5, Since 5*5 > 9, so fun(1, 4)
        // so (1+4)/2 == 2, Since 2*2 < 9, so fun(3, 4)
        // so (3+4)/2 == 3, Since 3*3 == 9, so return 3
        // ---
        // If you were using double instead of doing mid+1 and mid-1, you should probably be doing, 0.1, maybe
        // In Binary Search, we do, +1 because that is the next integer
        // Doing +1 and -1, in double, is similar to doing +2 and -3, say, for int
        // ---
        // Basically, in doing bs, 
        // if mid does not satisfy, then you have to search for the just next number on both sides, which for 
        // int is 1, for double maybe 0.00001
        // ---
        // But doing double and delta'ing 0.0001 does not make sense, because we are searching for an integer,
        // since the square root of a perfect square is always an integer
        long mid = (low + (high-low)/2);
        
        // mid == num/mid will cause rounding
        if(mid *mid == num)
            return true;
        
        else if(mid * mid < num)
            return isPerfectSquare(num, mid+1, high);
               
        return isPerfectSquare(num, low, mid-1);
    }
}
