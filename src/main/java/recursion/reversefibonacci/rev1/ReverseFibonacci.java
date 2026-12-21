/*
 * Solution1.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package recursion.reversefibonacci.rev1;

import java.util.ArrayList;

/**
 * @author aftabhassan
 *
 */
public class ReverseFibonacci {
    public static void main(String[] args) {
        ReverseFibonacci obj = new ReverseFibonacci();
        
        obj.reverseFibonacci(80, 50);
    }
    
    public void reverseFibonacci( int a, int b)
    {
        ArrayList<Integer> output = new ArrayList<>();
        output.add(a);output.add(b);
        int n = Integer.MAX_VALUE;
        while(n > 0)
        {
            n = a-b;
            output.add(n);
            a=b;
            b=n;
        }
        System.out.println(output);
    }
}
