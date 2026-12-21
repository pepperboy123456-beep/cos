/*
 * PracticeDisjointSet.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package graphs.disjointset.rev1;

import java.util.Hashtable;

/**
 * @author aftabhassan
 *
 */
public class PracticeDisjointSet_MakeSetAndUnion_FindSet {
    
    Hashtable<String, String> parent = new Hashtable<>();
    
    public static void main(String[] args) {
        PracticeDisjointSet_MakeSetAndUnion_FindSet ds = new PracticeDisjointSet_MakeSetAndUnion_FindSet();
        
        ds.union("1", "2");
        ds.union("2", "3");
        ds.union("4", "5");
        ds.union("6", "7");
        ds.union("5", "6");
        ds.union("3", "7");

        System.out.println(ds.findSet("1"));
        System.out.println(ds.findSet("2"));
        System.out.println(ds.findSet("3"));
        System.out.println(ds.findSet("4"));
        System.out.println(ds.findSet("5"));
        System.out.println(ds.findSet("6"));
        System.out.println(ds.findSet("7"));
    }
      
    public boolean union(String from, String to)
    {
        String fromSet = findSet(from);
        String toSet = findSet(to);
        
        if(fromSet.equals(toSet))
            return false;
        
//        parent.put(fromSet, toSet);
        parent.put(toSet, fromSet);
        return true;
    }
    
    public String findSet(String node)
    {
        while(parent.containsKey(node))//OR while(parent.get(node) != null)
        {
            node = parent.get(node);
        }
         
        return node;
    }
}
