/*
 * SumZero.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package arrays.zerosumsubarraysandsubsets;

import java.util.ArrayList;
import java.util.Hashtable;

/**
 * @author aftabhassan
 *
 */
public class SumZero {
    public static void main(String[] args) {
        SumZero obj = new SumZero();
        
        int[] a = {1, 4, -2, -2, 5, -4, 3};
//        int[] a = {1, 2, -3};
        obj.sumZero(a);
        
        obj.checkAllCombinationsMethod(a);
    }
    
    // Method 1
    // http://www.geeksforgeeks.org/find-if-there-is-a-subarray-with-0-sum/
    public void sumZero(int[] a) {

        ArrayList<String> output = new ArrayList<>();
        int sum = 0;
        Hashtable<Integer, Integer> seensSumsAndTheirPositions = new Hashtable<>();
        for(int i = 0;i<a.length;i++)
        {
            sum += a[i];
            if(seensSumsAndTheirPositions.containsKey(sum))
                output.add(addValues(a, seensSumsAndTheirPositions.get(sum)+1, i));
            else
                seensSumsAndTheirPositions.put(sum, i);
        }
        System.out.println(output);
    }
    
    public String addValues( int[] a, int low, int high)
    {
        String output = "";
        while(low<=high)
        {
            output += String.valueOf(a[low++]) + "|";
        }
        return output;
    }
    
    // Method 2 - n^2 loop
    
    // Method 3 - 2^n
    public void checkAllCombinationsMethod( int[] a )
    {
        ArrayList<Integer> al = new ArrayList<>();
        ArrayList<ArrayList<Integer>> output = new ArrayList<ArrayList<Integer>>(); 
        checkAllCombinationsHelper(a, 0, al, output);
    }
    public void checkAllCombinationsHelper( int[] a, int i, ArrayList<Integer> al, ArrayList<ArrayList<Integer>> output )
    {
        if(i == a.length)
        {
            if( al.size() > 0 && checkSum(al) == 0)
            {
                for(int k = 0;k<al.size();k++)
                {
                    System.out.print(al.get(k));
                }
                    
                System.out.println("");
            }
            return;
        }
        
        // not including
        checkAllCombinationsHelper(a, i+1, al, output);
        
        // including
        al.add(a[i]);
        checkAllCombinationsHelper(a, i+1, al, output);
        al.remove(al.size()-1);
    }
    public int checkSum(ArrayList<Integer> al)
    {
        int sum = 0;
        for(int val : al)
            sum += val;
        return sum;
    }
}
