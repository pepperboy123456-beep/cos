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
public class Practice {
    public List<Integer> findDisappearedNumbers(int[] a)
    {
        List<Integer> output = new ArrayList<Integer>();
        
        for(int i = 0;i<a.length;i++)
        {
            int num = Math.abs(a[i]);
            
            if(a[num-1]>0)//this check is needed because the element could occur twice
                a[num-1] *= -1;
        }
        
        for(int i = 0;i<a.length;i++)
        {
            if(a[i] > 0)
                output.add(i+1);
        }
        
        return output;
    }
}