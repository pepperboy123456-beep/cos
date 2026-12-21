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
public class Practice {
    public static void main(String[] args) {
        Practice obj = new Practice();
        
        String[][] tickets = {{"MUC", "LHR"}, {"JFK", "MUC"}, {"SFO", "SJC"}, {"LHR", "SFO"}};
        
        System.out.println(obj.findItinerary(tickets));
    }
       
    public List<String> findItinerary(String[][] tickets) {
        List<String> output = new ArrayList<>();
        
        // create the graph
        Hashtable<String, PriorityQueue<String>> map = new Hashtable<>();
        for(int i = 0;i<tickets.length;i++)
        {
            String source = tickets[i][0];
            String destination = tickets[i][1];
            PriorityQueue<String> neighbors = map.get(source);
            if(neighbors == null)
            {
                neighbors = new PriorityQueue<String>(tickets.length, new Comparator<String>(){
                    @Override
                    public int compare(String s1, String s2)
                    {
                        if(s1.compareTo(s2) < 1)
                            return -1;
                        else if(s1.compareTo(s2) >= 1)
                            return 1;
                        return 0;
                    }                    
                });                
            }
            neighbors.add(destination);
            map.put(source, neighbors);
        }
        
        // do hierholzer
        Stack<String> stack = new Stack<>();
        Stack<String> outputInReverse = new Stack<>();
        stack.add("JFK");
        while(stack.size() > 0)
        {
            String current = stack.peek();
            if(map.get(current) == null || map.get(current).size() == 0)
            {
                outputInReverse.push(current);
                stack.pop();
            }
            else
            {
                stack.push(map.get(current).poll());
            }
        }
        
        // create output
        while(outputInReverse.size() > 0)
            output.add(outputInReverse.pop());
        
        return output;
    }
}
