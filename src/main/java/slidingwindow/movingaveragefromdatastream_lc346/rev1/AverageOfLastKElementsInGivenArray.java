/*
 * AverageOfAllElementsSoFarInGivenStream.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package slidingwindow.movingaveragefromdatastream_lc346.rev1;

/**
 * @author aftabhassan
 *
 */
public class AverageOfLastKElementsInGivenArray {

    public static void main( String[] args ) {
        int[] a = new int[10];
        for(int i = 0;i<a.length;i++)
        {
//            a[i] = i+1;
            a[i] = (int)(Math.random()*20);
        }
            
        AverageOfLastKElementsInGivenArray obj = new AverageOfLastKElementsInGivenArray();
        obj.print( a );
        
        obj.average( a, 3 );
    }
    
    public void average(int[] a, int k)
    {
        double sum = 0;
        for(int i = 0;i<a.length;i++)
        {
            if(i < k)
            {
                sum += a[i];
                System.out.println( sum/(i+1) );
            }
            else
            {
                sum -= a[i-k];
                sum += a[i];
                System.out.println( sum/k );
            }
        }
    }
    
    public void print(int[] a)
    {
        for(int i : a)
            System.out.print( i + " ");
        System.out.println( "" );
    }
}
