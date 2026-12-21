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
package bitmanipulation.rightmostsetbitofanumber.rev1;

/**
 * @author aftabhassan
 *
 */
public class Naive {
    public static void main(String[] args) {
        Naive obj = new Naive();
        
        for(int i = 0;i<10;i++)
            System.out.println(obj.findRightMostSetBitOfANumber(i));
        
//        System.out.println(obj.findRightMostSetBitOfANumber(4));
    }
    
    public int findRightMostSetBitOfANumber(int n)
    {
        int count = 0;
        while(n > 0)
        {
            if( (n & 1) != 0)
                return count;
            
            n >>= 1;
            count++;
        }
        return -1;
    }
}
