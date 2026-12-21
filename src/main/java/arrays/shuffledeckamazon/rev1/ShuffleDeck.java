/*
 * ShuffleDeck.java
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
public class ShuffleDeck {
    public static void main(String[] args) {
     
    }
    
    public void shuffle( int[] deck )
    {
        
    }
    
    public void shuffle( int[] deck, int high )
    {
        if(high < 0)
            return;
        
        int indexOfSlotToReplaceWith = (int)(Math.random()*high) + 1;
        swap(deck, indexOfSlotToReplaceWith, high);
        
        shuffle(deck, high-1);
    }
    
    public void shuffleIterative( int[] a)
    {
        for(int i = 0;i<a.length;i++)
        {
            int indexOfSlotToReplace = i;
            int indexOfSlotToReplaceWith = i + (int)Math.random()%(a.length-i);
            swap(a, indexOfSlotToReplace, indexOfSlotToReplaceWith);
        }
    }
    
    public void swap(int[] a, int i, int j)
    {
        int t = a[i];
        a[i] = a[j];
        a[j] = t;
    }
}
