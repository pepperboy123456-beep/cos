/*
 * Aftab.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package graphs.reconstructitinerary_lc332.rev1;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Hashtable;
import java.util.List;
import java.util.PriorityQueue;
import java.util.Stack;

/**
 * @author aftabhassan
 *
 */
public class Aftab {
    public static void main(String[] args) {
//        String[][] tickets = {{"MUC", "LHR"}, {"JFK", "MUC"}, {"SFO", "SJC"}, {"LHR", "SFO"}};
        String[][] tickets = {{"JFK","SFO"},{"JFK","ATL"},{"SFO","ATL"},{"ATL","JFK"},{"ATL","SFO"}};
        
        Aftab obj = new Aftab();
        
        System.out.println(obj.findItinerary(tickets));
    }
    
    public List<String> findItinerary(String[][] tickets) {
        Stack<String> path = new Stack<>();
        
        // create adj list
        Hashtable<String, PriorityQueue<String>> adjList = new Hashtable<>();
        for(int i = 0;i<tickets.length;i++)
        {
            PriorityQueue<String> adjListhere = adjList.get(tickets[i][0]);
            if(adjListhere == null)
                adjListhere = new PriorityQueue<>(tickets.length, new Comparator<String>() {
                    @Override
                    public int compare(String s1, String s2)
                    {
                        return s1.compareTo(s2);
                    }
                });
            adjListhere.add(tickets[i][1]);
            adjList.put(tickets[i][0], adjListhere);
        }
        
        // start from JFK - given
        Stack<String> stack = new Stack<>();
        stack.push("JFK");
        while(stack.size() > 0)
        {
            String key = stack.peek();
            if(adjList.get(key) == null || adjList.get(key).size() == 0)
            {
                path.push(key);
                stack.pop();
            }
                
            else
                stack.push(adjList.get(key).poll());
        }
        
        // saving output in forward order
        List<String> output = new ArrayList<>();
        while(path.size() > 0)
        {
            output.add(path.pop());
        }
        
        return output;
    }
}
