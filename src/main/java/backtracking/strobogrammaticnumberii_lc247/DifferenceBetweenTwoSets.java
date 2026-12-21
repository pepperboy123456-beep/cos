/*
 * DifferenceBetweenTwoSets.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package backtracking.strobogrammaticnumberii_lc247;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/**
 * @author aftabhassan
 *
 */
public class DifferenceBetweenTwoSets {
    
    Set<Integer> setA = new HashSet<>();
    Set<Integer> setB = new HashSet<>();
    
    public static void main(String[] args) {
        
        DifferenceBetweenTwoSets obj = new DifferenceBetweenTwoSets();
       
    }
    
    public DifferenceBetweenTwoSets() {
        int[] a = {6699,9696,1691,8698,6969,9966,1961,8968,6119,9116,1111,8118,6889,9886,1881,8888};
        int[] b = {1001,1111,1691,1881,1961,6009,6119,6699,6889,6969,8008,8118,8698,8888,8968,9006,9116,9696,9886,9966};
        int[] c = {6699, 9696, 1691, 8698, 6969, 9966, 1961, 8968, 6119, 9116, 1111, 8118, 6889, 9886, 1881, 8888, 6009, 9006, 1001, 8008};
        int[] d = {6699, 9696, 1691, 8698, 6969, 9966, 1961, 8968, 6119, 9116, 1111, 8118, 6889, 9886, 1881, 8888, 6009, 9006, 1001, 8008};
        
        Arrays.sort(a);
        Arrays.sort(b);
        Arrays.sort(c);
        Arrays.sort(d);
        
        System.out.println("Earlier answer");
        printArray(a);
        
        System.out.println("Correct answer");
        printArray(b);
        
        System.out.println("Going crazy with zeros");
        printArray(c);
        
        System.out.println("The n m thing for zeros");
        printArray(d);
        
        for(int i = 0;i<a.length;i++)
            setA.add(a[i]);
        for(int i = 0;i<b.length;i++)
            setB.add(b[i]);
    }
    
    public void InAButNotB()
    {
        
    }
    
    public void InAAndB()
    {
        
    }
    
    public void InBButNotA()
    {
        
    }
    
    public void printArray(int[] a)
    {
        for(int i = 0;i<a.length;i++)
            System.out.print(a[i] + " ");
        System.out.println("");
    }
}
