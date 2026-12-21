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
package heap.kthsmallestelementinasortedmatrix_lc378.rev1;

import java.util.Comparator;
import java.util.PriorityQueue;

/**
 * @author aftabhassan
 *
 */
public class Solution {
    public static void main(String[] args) {
  
        int[][] matrix = { {1,  5,  9},{10, 11, 13},{12, 13, 15} };
        int k = 8;
        
        Solution obj = new Solution();
        
        System.out.println(obj.kthSmallest(matrix, k));
    }
    
    public int kthSmallest(int[][] matrix, int k) {
        
        PriorityQueue<Element> minHeap = new PriorityQueue<Element>(matrix[0].length, new Comparator<Element>(){
            @Override
            public int compare(Element e1, Element e2)
            {
                return e1.val - e2.val;
            }
        });
        
        for(int i = 0;i<matrix[0].length;i++)
            minHeap.add(new Element(0, i, matrix[0][i]));
        
        Element element = null;
        while(k > 0)
        {
            element = minHeap.poll();
            
            int row = element.i;
            int col = element.j;
            
            if(row +1 < matrix.length)
                minHeap.add(new Element(row+1, col, matrix[row+1][col]));
            
            k--;
        }
        
        return element.val;
    }
}

class Element
{
    int i;
    int j;
    int val;
    
    
    public Element( int i, int j, int val ) {
        this.i = i;
        this.j = j;
        this.val = val;
    }
    
    public String toString()
    {
        return "[i:"+i+",j:"+j+",val:"+val+"]";
    }
}
