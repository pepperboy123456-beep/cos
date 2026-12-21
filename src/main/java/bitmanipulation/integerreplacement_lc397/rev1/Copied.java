/*
 * Copied.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package bitmanipulation.integerreplacement_lc397.rev1;

/**
 * @author aftabhassan
 *
 */
public class Copied {
    public static void main(String[] args) {
        
    }
    
    public int integerReplacement(int n) {
        int c = 0;
        
        while (n != 1)
        {
            if ((n & 1) == 0)
            {
                n >>>= 1;
            }
            else if (n == 3 || ((n >>> 1) & 1) == 0)
            {
                --n;
            }
            else
            {
                ++n;
            }
            ++c;
        }
        return c;
    }
}
