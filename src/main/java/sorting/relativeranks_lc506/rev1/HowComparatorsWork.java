/*
 * HowComparatorsWork.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package sorting.relativeranks_lc506.rev1;

import java.util.Arrays;
import java.util.Comparator;

/**
 * @author aftabhassan
 * http://stackoverflow.com/questions/42981369/does-comparator-use-a-heap-internally
 * http://stackoverflow.com/questions/42986806/why-doesnt-this-comparator-segregate-odd-and-even-numbers-correcly
 */
public class HowComparatorsWork {
    public static void main(String[] args) {
        HowComparatorsWork obj = new HowComparatorsWork();
        
        obj.understandHowComparatorsWork();
        obj.evenOddComparator();
    }
    
    public void understandHowComparatorsWork()
    {
        Integer[] a = {4,3,1,2,5};

        Arrays.sort(a, new Comparator<Integer>()
            {
                @Override
                public int compare(Integer a1, Integer a2)
                {
                    if(a1 < a2)
                        return -1;
                    if(a1 == a2)
                        return 0;
                    return 1;
                    
//                    print(a);
//                    
//                    System.out.println("");
//                    System.out.println(a1 + "," + a2);
//                    return a1 - a2;
                }
            });
        print(a);
    }
    
    public void evenOddComparator()
    {
        Integer[] a = {1,3,4,6,5,9,2,7,0,8};
//        Integer[] a = {3,4};
//        Integer[] a = {3,3,3,3,3,3};

        Arrays.sort(a, new Comparator<Integer>()
            {
                @Override
                public int compare(Integer a1, Integer a2)
                {
                    if( a1%2 == a2%2 )
                        return 0;
                    if( ((a1%2) == 1) && ((a2%2) == 0))
                        return 1;
                    return -1;
                }
            
//                final int BEFORE = -1;
//                final int EQUAL = 0;
//                final int AFTER = 1;
//    
//                @Override
//                public int compare(Integer o1, Integer o2) {
//                    if (o1 % 2 == 0 && o2 % 2 != 0) {
//                        return BEFORE;
//                    } else if (o1 % 2 != 0 && o2 % 2 == 0) {
//                        return AFTER;
//                    } else if (o1 % 2 == 0 && o2 % 2 == 0) {
//                        return o1.compareTo(o2);
//                    } else if (o1 % 2 != 0 && o2 % 2 != 0) {
//                        return o2.compareTo(o1);
//                    }
//                   
//                    return EQUAL;
//                }
            });
        print(a);   
    }
    
    public void print(Integer[] a)
    {
        for(int i = 0;i<a.length;i++)
            System.out.print(a[i] + " ");
        System.out.println("");
    }
}
