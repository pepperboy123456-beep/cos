/*
 * ALToArray_ArrayToAL.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package javalanguage.basics;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * @author aftabhassan
 *
 *http://stackoverflow.com/questions/42755237/converting-array-of-int-to-arraylist-and-vice-versa
 */
public class ALToArray_ArrayToAL {
    public static void main(String[] args) {
        ALToArray_ArrayToAL obj = new ALToArray_ArrayToAL();
        
        obj.populateALUsingArray();
    }
    
    public void populateArrayUsingAL()
    {
        ArrayList<Integer> al = new ArrayList<>();
        al.add(1);al.add(2);al.add(3);al.add(4);
        
        /* Don't want to do the following, is there a better way */
        int[] a = new int[al.size()];
        for(int i = 0;i<al.size();i++)
            a[i] = al.get(i);
        
//        /* This does not work either */
//        int[] b = al.toArray(new int[al.size()]);
    }
    
    public void populateALUsingArray()
    {
//        /* This does not work, and results in a compile time error */
//        int[] a = {1,2,3};
//        ArrayList<Integer> al = new ArrayList<>(Arrays.asList(a));
        
        ArrayList<String> dict = new ArrayList<>(Arrays.asList( "hot","dot","dog","lot","log","cog" ));
        System.out.println(dict);
        
        ArrayList<Integer> dictInt = new ArrayList<>(Arrays.asList( 1,2,3,4,5 ));
        System.out.println(dictInt);
        
        /* Does not work because I want an array of ints, not int[] */
        int[] b = {4,5,6};
        List list = new ArrayList(Arrays.asList(b));
        for(int i = 0;i<list.size();i++)
            System.out.print(list.get(i) + " ");
    }
}
