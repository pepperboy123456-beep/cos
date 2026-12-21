/*
 * ArrayOfLinkedLists.java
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
import java.util.LinkedList;

/**
 * @author aftabhassan
 * http://stackoverflow.com/questions/42878691/creating-an-array-of-arraylists-in-java
 */
public class ArrayOfLinkedLists {
    public static void main(String[] args) {
        
    }
    
    public void test()
    {
        int[] a = new int[10];
        
        //array of linked lists
        ArrayList<Integer> al = new ArrayList<>();
//        ArrayList<Integer>[] aal = new ArrayList<>()[10];
        ArrayList<Integer>[] aal = new ArrayList[10];
        
        LinkedList<Integer> ll = new LinkedList<>();
//        LinkedList<Integer>[] all = new LinkedList<>()[10];
        LinkedList<Integer>[] all = new LinkedList[10];
    }
}
