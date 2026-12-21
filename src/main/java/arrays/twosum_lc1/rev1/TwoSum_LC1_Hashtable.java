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

import java.util.Hashtable;

/**
 * @author aftabhassan
 *
 */
/*
 * https://leetcode.com/problems/two-sum/
 * 
 * Note to aftab:
 * I was initially saving the count in the value part of the Hashtable. Instead, you could save the index, which is 
 * what is asked in question.
 * 
 * This question clearly states that, "You may assume that each input would have exactly one solution."
 * 
 * Enhancements
 * ------------
 * 1. If multiple answers were needed, just remove the break
 * 2. If duplicates existed, ie , say the array looked like
 *    0 1 2 3 4 5 6 7 8 9 10 11 12 13 14
 *    0 1 1 1 2 2 3 3 4 4 5  5  6  6  6
 *    then, instead of saving the array index, I should save an array list of indices   
 */
public class TwoSum_LC1_Hashtable {
    public static void main( String[] args ) {
        
        int[] a = {0,1,2,3,3,4,5,6};
        int target = 6;
        
        TwoSum_LC1_Hashtable obj = new TwoSum_LC1_Hashtable();
        obj.twoSum( a, target );
    }
    
    public int[] twoSum(int[] a, int target) {
        int[] output = new int[2];
        Hashtable<Integer, Integer> myHashtable = new Hashtable<>();
        
        for(int i = 0;i<a.length;i++)
        {
            // Aftab : I think you should also make sure that this is not equal to i
            // otherwise, say, you have a 0 in the array, and you're looking to make 0
            // then 0+0 will always be 0, it would report, even if there's only 0 in the
            // array. And for the same reason, you also ALWAYS have to store indices, to
            // avoid counting the same element twice
            if(myHashtable.containsKey( target-a[i] ))
            {
                output[0] = myHashtable.get( target-a[i] );
                output[1] = i;
//                print( output, a );
//                break;
            }
            else
            {
                myHashtable.put( a[i], i );
            }
        }

        return output;
    }
    
    public void print(int[] output, int[] a){
        System.out.println( "{" + a[output[0]] + "," + a[output[1]] + "}");
    }
}
