/*
 * Practice.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package arrays.shuffledeckamazon.rev1;

/**
 * @author aftabhassan
 *
 */
public class Practice2_AttendedIKAdHocAlumniGoodFeedback {
    
    public static void main(String[] args) {
        int[] a = {1, 2, 3, 4, 5};
        
        Practice2_AttendedIKAdHocAlumniGoodFeedback obj = new Practice2_AttendedIKAdHocAlumniGoodFeedback();
        
        obj.print(a);
        obj.shuffle(a);
        obj.print(a);
    }
    
    public void shuffle( int[] deck )
    {
        for(int i = deck.length; i>0; i--)
        {
            int posToSwap = (int)(Math.random()*i);
            swap(deck, i-1, posToSwap);
        }
    }
    
    public void swap(int[] a, int i, int j)
    {
        int t = a[i];
        a[i] = a[j];
        a[j] = t;
    }
    
    public void print(int[] a)
    {
        for(int i = 0;i<a.length;i++)
            System.out.print(a[i] + " ");
        System.out.println("");
    }
}
