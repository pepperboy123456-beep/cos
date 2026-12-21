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
public class Practice {
    
    public static void main(String[] args) {
        int[] a = {1, 2, 3, 4, 5};
        
        Practice obj = new Practice();
        
        obj.print(a);
        obj.shuffle(a);
        obj.print(a);
    }
    
    public void shuffle( int[] deck )
    {
        // deck.length-1 because when there is only one option, nothing to shuffle
        for(int i = 0;i<deck.length-1;i++)
        {
            int start = i;// i, not i+1, because the replacement at deck[i] could be deck[i] itself
            int end = deck.length;// not deck.length-1, because Math.random() is upper bound exclusive
                                   
            int replacement = (int)Math.random()*(end-start) + start;
            
            swap(deck, i, replacement);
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
