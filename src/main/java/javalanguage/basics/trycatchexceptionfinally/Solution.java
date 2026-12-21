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
package javalanguage.basics.trycatchexceptionfinally;

/**
 * @author aftabhassan
 *
 */
public class Solution {
    public static void main(String[] args) {
        Solution obj = new Solution();
        
        obj.fun();
    }
    
    public void fun()
    {
        try{
            int a = 5/0;
            System.out.println("This is not going to be executed");
        }
        catch(Exception e)
        {
            System.out.println("came inside the exception, you don't need throw");
            System.out.println(e);
        }
        finally
        {
            System.out.println("Irrespective of anything, just come here");
        }
    }
}
