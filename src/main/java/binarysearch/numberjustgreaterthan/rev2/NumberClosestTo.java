/*
 * NumberJustLessThan.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package binarysearch.numberjustgreaterthan.rev2;

/**
 * @author aftabhassan
 *
 */
public class NumberClosestTo {
    public static void main( String[] args ) {
        int[] a = {10, 30, 50, 70, 90, 100};
        
        NumberClosestTo obj = new NumberClosestTo();
//        for(int i = -10;i<110;i++)
//        {
//            System.out.println( "i == " + i );
//            System.out.println( obj.search( a, i, 0, a.length-1 ) );
//            System.out.println( obj.search( a, Integer.MAX_VALUE, i,  0, a.length-1 ) );
//            System.out.println( obj.searchNoMin( a, i, 0, a.length-1 ) );
//            System.out.println( "" );
//        }
            
        System.out.println( obj.search( a, 60, 0, a.length-1 ) );
//        System.out.println( obj.search( a, Integer.MAX_VALUE, -1,  0, a.length-1 ) );
        System.out.println( obj.searchNoMin( a, 60,  0, a.length-1 ) );
        System.out.println( obj.searchMicrosoft( a, 60, 0, a.length-1 ) );
    }
     
    public int search(int[] a, int key, int low, int high)
    {
        //return a very high value, so it won't be the answer
        if(low > high)
            return Integer.MAX_VALUE; 
        
        int mid = (low+high)/2;
        
        if(a[mid] == key)
        {
            return a[mid];
        }
        
        //no point searching right, since everything on the right will be even greater than a[mid]
        else if(a[mid] > key)
        {
            int left = search( a, key, low, mid-1 );
            return left!=Integer.MAX_VALUE && Math.abs( left-key ) < Math.abs( a[mid]-key )?left:a[mid];
        }
            
        //no point searching left, since everything on the right will be even greater than a[mid]
        else
        {
            int right = search( a, key, mid+1, high );
            return Math.abs( right-key ) < Math.abs( a[mid]-key )?right:a[mid];
        }
    }
    
    /*
     * In this method, at every point, you are basically saving the best answer at that point/from the main upto that that point
     * in closest question, you still
     * have to compare the magnitude, and check with prev, because it's possible that there is a number in the other direction
     * which is smaller diff in terms of magnitude  
     */
    public int search(int[] a, int prev, int key, int low, int high)
    {
        if(low > high)
            return prev;
        
        int mid = (low + high)/2;
        
        if(a[mid] == key)
            return key;
        
        /* look left, everything to the right is even larger than a[mid], but a[mid] is already bigger than key */
        else if( a[mid] > key )
        {
            if( Math.abs(a[mid]-key) < Math.abs( prev-key ))
                return search( a, a[mid], key, low, mid-1 );
            else
            {
                if( prev!=Integer.MAX_VALUE )
                    return search( a, prev, key, low, mid-1 );
                else
                    return search( a, a[mid], key, low, mid-1 );
            }
                
        }
        
        else
        {
            if( prev!=Integer.MAX_VALUE && Math.abs(a[mid]-key) < Math.abs( prev-key ))
                return search( a, a[mid], key, mid+1, high );
            else
            {
                if( prev!=Integer.MAX_VALUE )
                    return search( a, prev, key, mid+1, high );
                else
                    return search( a, a[mid], key, mid+1, high );
            }
                
        }
    }
    
    public int searchNoMin(int[] a, int key, int low, int high)
    {
        if(low > high)
            return Integer.MAX_VALUE;
        
        int mid = (low + high)/2;
        
        if(a[mid] == key)
            return mid;
        
        else if(a[mid] > key)
        {
            int left = searchNoMin( a, key, low, mid-1 );
            if(left == Integer.MAX_VALUE)
                return a[mid];
            else
                return Math.abs( a[mid]-key ) < Math.abs( left-key )?a[mid]:left;
        }
        
        else
        {
            int right = searchNoMin( a, key, mid+1, high );
            if(right == Integer.MAX_VALUE)
                return a[mid];
            else
                return Math.abs( a[mid]-key ) < Math.abs( right-key )?a[mid]:right;
        }
    }
    
    public int searchMicrosoft(int[] a, int key, int low, int high )
    {
        if(low > high)
            return Integer.MAX_VALUE;
        
        int mid = (low + (high-low)/2);
        if(a[mid] == key)
            return key;
        else if(a[mid] > key)
        {
            int left = searchMicrosoft(a, key, low, mid-1);
            if( left!= Integer.MAX_VALUE && (Math.abs(key-a[mid]) > Math.abs(key-left)) )
                return left;
            return a[mid];
        }
        else
        {
            int right = searchMicrosoft(a, key, mid+1, high);
            if( right != Integer.MAX_VALUE && (Math.abs(key-a[mid]) > Math.abs(key-right)) )
                return right;
            return a[mid];
        }
    }
}
