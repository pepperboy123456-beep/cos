/*
 * Aftab.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package math.makenumbersmatch;

/**
 * @author aftabhassan
 *
 */
public class Aftab {
    public static void main(String[] args) {
        Aftab obj = new Aftab();
        
        obj.MakeTheNumbersMatch(30, 3, 2, 1);
    }
    
    public void MakeTheNumbersMatch(int a, int b, int x, int y)
    {
        while(a!=x || b!=y)
        {
            if(a> x)
            {
                a--;
            }
            else/* if(a < x)*/
            {
                a++;
            }
            
            if(b>y)
            {
                b--;
            }
            else/* if(b<y)*/
            {
                b++;
            }
        }
        
        System.out.println("a=="+a+",x=="+x+"b=="+b+",y=="+y);
    }
}
