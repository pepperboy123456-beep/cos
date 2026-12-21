/*
 * TwoSum_LC1.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package arrays.twosum_lc1.rev1;

import java.util.Arrays;

/**
 * @author aftabhassan
 *
 */
/*
 * https://leetcode.com/problems/two-sum/
 * 
 * The problem here is that, since indices are asked, upon sorting you'll lose the original indices
 *    
 */
public class TwoSum_LC1_TwoPointerMethodWithDuplicates {
    public static void main( String[] args ) {
        
//        int[] a = {3,2,4};
        int[] a = {0, 0, 2, 3, 3, 3, 3, 4, 5, 6, 6};
        int target = 6;
        
        TwoSum_LC1_TwoPointerMethodWithDuplicates obj = new TwoSum_LC1_TwoPointerMethodWithDuplicates();
        
        System.out.println( "Printing value, not indices, since upon sorting I lose the original indices" );
        int[] output = obj.twoSum( a, target );
//        obj.print( output );
    }
    
    public int[] twoSum(int[] a, int target) {
        int[] output = new int[2];
        
        Arrays.sort( a );
        for(int start=0,end=a.length-1;start<end; )
        {
            if(a[start] + a[end] == target)
            {
                output[0] = a[start];
                output[1] = a[end];
                
                while(a[start] == output[0] && start<end)
                {
                    while(a[end] == output[1] && start<end)
                    {
                        print( output );
                        end--;
                    }
                    
                    if( start<end)
                        print( output );
                    start++;
                }
            }
            
            //too less, increment
            else if(a[start] + a[end] < target)
            {
                start++;
            }
            
            //too much, decrement
            else
            {
                end--;
            }    
        }

        return output;
    }
    
    public void print(int[] output, int[] a){
        System.out.println( "{" + a[output[0]] + "," + a[output[1]] + "}");
    }
    public void print(int[] a){
        System.out.println( "{" + a[0] + "," + a[1] + "}");
    }
}