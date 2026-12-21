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
public class Practice2 {
    public static void main(String[] args) {
  
        int[][] matrix = { {1,  5,  9},{10, 11, 13},{12, 13, 15} };
        int k = 8;
        
        Practice2 obj = new Practice2();
        
        System.out.println(obj.kthSmallest(matrix, k));
    }
    
    public int kthSmallest(int[][] matrix, int k) {
        PriorityQueue<Data> minHeap = new PriorityQueue<Data>(k, new Comparator<Data>(){
            @Override
            public int compare(Data d1, Data d2)
            {
                if(d1.val < d2.val)
                    return -1;
                else if(d1.val > d2.val)
                    return 1;
                return 0;
            }
        });
        
        for(int i = 0;i<matrix.length;i++)
            minHeap.add(new Data(i, 0, matrix[i][0]));
        
        while(minHeap.size() > 0 && k > 0)
        {
            Data data = minHeap.poll();

            if(k == 1)
                return data.val;
            
            if(data.j+1 < matrix[0].length)
                minHeap.add(new Data(data.i, data.j+1, matrix[data.i][data.j+1]));
            
            k--;            
        }
        return -1;
    }
    
    class Data
    {
        int i;
        int j;
        int val;
        
        public Data(int i, int j, int val) {
            this.i = i;
            this.j = j;
            this.val = val;
        }
    }
}
