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
package arrays.findallnumbersdisappearedinanarray_lc448.rev2;

import java.util.ArrayList;
import java.util.List;

/**
 * @author aftabhassan
 *
 */
public class Practice2 {
        
    public static void main(String[] args) {
         int[] a = {4,3,2,7,8,2,3,1};
    
         Practice2 obj = new Practice2();
         System.out.println(obj.findDisappearedNumbers(a));
    }
    
    public List<Integer> findDisappearedNumbers(int[] a)
    {
        List<Integer> output = new ArrayList<>();
        
        for(int i = 0;i<a.length;i++)
        {
            int loc = Math.abs(a[i])-1;
            if(a[loc] >= 0)
                a[loc] *= -1;
        }
        
        for(int i = 0;i<a.length;i++)
        {
            if(a[i] > 0)
                output.add(i+1);
        }
        
        return output;
    }
}