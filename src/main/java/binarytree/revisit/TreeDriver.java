/*
 * TreeDriver.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package binarytree.revisit;

/**
 * @author aftabhassan
 *
 */
public class TreeDriver {
    Tree tree;
    
    public TreeDriver() {
        tree = new Tree();
    }
    
    public static void main(String[] args) {
        TreeDriver obj = new TreeDriver();
        
        obj.insert();        
        
    }
    
    public void insert()
    {
//        int[] vals = {100, 50, 150, 25, 75, 125, 175, 12};
        int[] vals = {30, 40, 60, 20, 50, 35, 45};
        
        for(int i = 0;i<vals.length;i++)
            tree.insert(vals[i]);   
    }
}
