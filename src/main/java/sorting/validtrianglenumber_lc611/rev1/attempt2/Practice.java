/*
 * Copied.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package sorting.validtrianglenumber_lc611.rev1.attempt2;

import java.util.Arrays;

/**
 * @author aftabhassan
 *
 */
public class Practice {
    public static void main(String[] args) {
        Practice obj = new Practice();
        
//        int[] a = {1, 2, 3, 4, 5, 6, 6};
//        int[] a = {2, 2, 3, 4};
        int[] a = {1, 2, 3, 4, 5, 6};
        
        System.out.println(obj.triangleNumber(a));
    }
    
    public int triangleNumber(int[] a) {
        int count = 0;
        
        if(a.length < 3)
            return 0;
        
        Arrays.sort(a);
        
        for(int thirdIndex = a.length-1; thirdIndex >=2; thirdIndex--)
        {
            int secondIndex = thirdIndex-1;
            int firstIndex = 0;
            while(firstIndex < secondIndex)
            {
                if( (a[firstIndex] + a[secondIndex]) > a[thirdIndex] )
                {
                    count += (secondIndex-firstIndex);
//                    for(int k = firstIndex;k<secondIndex;k++)
//                        System.out.println(k+","+secondIndex+","+thirdIndex);
//                    System.out.println("");
                    secondIndex--;
//                    thirdIndex--;
                }
                else
                    firstIndex++;
            }
        }
        
//        int firstIndex = 0, secondIndex = a.length-2, thirdIndex = a.length-1;
//        while(secondIndex > firstIndex)
//        {
//            if( (a[firstIndex] + a[secondIndex]) > a[thirdIndex] )
//            {
//                count += (secondIndex-firstIndex);
//                for(int k = firstIndex;k<secondIndex;k++)
//                    System.out.println(k+","+secondIndex+","+thirdIndex);
//                System.out.println("");
//                secondIndex--;
//                thirdIndex--;
//            }
//            else
//                firstIndex++;
//        }
        
        return count;
    }
}
