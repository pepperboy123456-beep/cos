/*
 * AddToEndOfArrayList.java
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

/**
 * @author aftabhassan
 *
 */
public class AddToEndOfArrayList {
    public static void main(String[] args) {
        AddToEndOfArrayList obj = new AddToEndOfArrayList();
        
        obj.test();
    }
    
    public void test()
    {
        ArrayList<Integer> al = new ArrayList<>();
        
        for(int i = 0;i<9;i++)
        {
            al.add(0, i);
        }
            
        System.out.println(al);
    }
}
