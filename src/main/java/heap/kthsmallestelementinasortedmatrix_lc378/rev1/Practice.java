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
public class Practice {
    public static void main(String[] args) {
  
        int[][] matrix = { {1,  5,  9},{10, 11, 13},{12, 13, 15} };
        int k = 8;
        
        Practice obj = new Practice();
        
        System.out.println(obj.kthSmallest(matrix, k));
    }
    
    public int kthSmallest(int[][] matrix, int k) {
        
        PriorityQueue<ElementP> minHeap = new PriorityQueue<>(k, new Comparator<ElementP>() {
            @Override
            public int compare(ElementP e1, ElementP e2)
            {
                if(e1.val < e2.val)
                    return -1;
                return 1;
            }
        });
        
        for(int i = 0;i<matrix.length;i++)
            minHeap.add(new ElementP(i, 0, matrix[i][0]));
        
        ElementP element = null;
        while(k > 0)
        {            
            element = minHeap.poll();
            
            int row = element.i;
            int col = element.j;
            
            if(col + 1 < matrix[0].length)
                minHeap.add(new ElementP(row, col+1, matrix[row][col+1]));
            
            k--;
        }
        
        return element.val;
    }
        
       
}

class ElementP
{
    int i;
    int j;
    int val;
    
    
    public ElementP( int i, int j, int val ) {
        this.i = i;
        this.j = j;
        this.val = val;
    }
    
    public String toString()
    {
        return "[i:"+i+",j:"+j+",val:"+val+"]";
    }
}
