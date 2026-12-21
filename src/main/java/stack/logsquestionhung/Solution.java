/*
 * Solution.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package stack.logsquestionhung;

import java.util.ArrayList;
import java.util.Stack;

/**
 * @author aftabhassan
 * https://www.onlinegdb.com/Hk765nTTZ
 */
public class Solution {
    
    ArrayList<Data> input;
    
    public Solution() {        
        input = new ArrayList<>();
        
        // Test case 1
//        input.add(new Data("foo", "start", 0));
//        input.add(new Data("bar", "start", 2));
//        input.add(new Data("bar", "end", 4));
//        input.add(new Data("bar", "start", 6));
//        input.add(new Data("bar", "end", 7));
//        input.add(new Data("foo", "end", 9));
        
        // Test case 2
//        input.add(new Data("foo", "start", 0));
//        input.add(new Data("bar", "start", 2));
//        input.add(new Data("yak", "start", 4));
//        input.add(new Data("yak", "end", 6));
//        input.add(new Data("bar", "end", 7));
//        input.add(new Data("foo", "end", 9));
        
        // Test case 3
//        input.add(new Data("bar", "start", 0));
//        input.add(new Data("bar", "start", 2));
//        input.add(new Data("bar", "end", 4));
//        input.add(new Data("bar", "end", 6));
        
        // Test case 4
//        input.add(new Data("foo", "start", 0));
//        input.add(new Data("bar", "start", 1));
//        input.add(new Data("foo", "start", 2));
//        input.add(new Data("foo", "end", 3));
//        input.add(new Data("bar", "end", 4));
//        input.add(new Data("foo", "end", 5));
        
//         Test case 5
//        input.add(new Data("foo", "start", 0));
//        input.add(new Data("bar", "start", 1));
//        input.add(new Data("bar", "end", 2));
//        input.add(new Data("bar", "start", 3));
//        input.add(new Data("bar", "end", 4));
//        input.add(new Data("foo", "end", 5));
        
//        Test case 6
       input.add(new Data("foo", "start", 0));
       input.add(new Data("foo", "start", 1));
       input.add(new Data("foo", "start", 2));
       input.add(new Data("foo", "end", 5));
       input.add(new Data("foo", "end", 7));
       input.add(new Data("foo", "end", 9));
    }
    
    public static void main(String[] args) {
        Solution obj = new Solution();
       
        System.out.println(obj.processLogs(obj.input));
    }
    
    public ArrayList<String> processLogs(ArrayList<Data> input)
    {
        ArrayList<String> output = new ArrayList<String>();
        Stack<Data> stack = new Stack<>();
        for(int i = 0;i<input.size();i++)
        {
            Data current = input.get(i);
            if(current.type.equals("start"))
                stack.push(current);
            else
            {
                int latency = 0;
                Data previous = null;
                while(stack.size() > 0)
                {
                    previous = stack.pop();
                    if(previous.methodName.equals(current.methodName))
                        break;
                    
                    if(previous.type.equals("latencyOfSubFunction"))
                        latency -= previous.timeStamp;                    
                }
                latency = current.timeStamp + latency - previous.timeStamp;
                output.add("Method " + current.methodName + ", called at : "+previous.timeStamp+", finished at : "+current.timeStamp+", latency : " + latency);
                System.out.println("Method " + current.methodName + ", called at : "+previous.timeStamp+", finished at : "+current.timeStamp+", latency : " + latency);
                
                stack.push(new Data("", "latencyOfSubFunction", current.timeStamp -previous.timeStamp));
            }
        }
        
        return output;
    }
    
    public class Data
    {
        String methodName;
        String type;//[start,end,latencyOfSubFunction]
        int timeStamp;
        
        public Data(String methodName, String type, int timeStamp) {
            this.methodName = methodName;
            this.type = type;
            this.timeStamp = timeStamp;
        }
        
        @Override
        public String toString()
        {
            return "["+methodName+","+type+","+timeStamp+"]";
        }
    }
}
