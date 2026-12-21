/*
 * MaxHeap.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package heap.basics;

/**
 * @author aftabhassan
 *
 */
public class MaxHeapPractice2 {
        
    int[] maxHeap;
    int totalElements;

    public MaxHeapPractice2(int size) {
        maxHeap = new int[size];
        totalElements = 0;
    }
    
    public static void main(String[] args) 
    {                
        int[] a = {0, 1, 2, 3};
        
        MaxHeapPractice2 obj = new MaxHeapPractice2(5);
        
        for(int i = 0;i<a.length;i++)
        {
            obj.totalElements++;
            obj.maxHeap[i] = a[i];
        }
            
        
        obj.print();
        obj.heapify();
        obj.print();
        
        obj.insert(10);
        obj.print();
        
        System.out.println(obj.delete());
        obj.print();
        
        System.out.println(obj.delete());
        obj.print();
    }
    
    // heapify uses bubble down
    public void heapify()
    {
        for(int i = (totalElements-1-1)/2; i>=0; i--)
        {
            bubbleDown(i);
        }
    }
    public void bubbleDownRecursive(int pos)
    {
        if(pos >= totalElements)
            return;
        int left = pos*2 + 1;
        int right = pos*2 + 2;
        int maxIndex = pos;
        if(maxIndex<totalElements && maxHeap[maxIndex] < maxHeap[left])
            maxIndex = left;
        if(maxIndex<totalElements && maxHeap[maxIndex] < maxHeap[right])
            maxIndex = right;
        if(pos != maxIndex)
        {
            swap(pos, maxIndex);
            bubbleDownRecursive(maxIndex);
        }
    }   
    public void bubbleDown(int pos)
    {
        while(pos < totalElements)
        {
            int left = pos*2 + 1;
            int right = pos*2 + 2;
            int maxIndex = pos;
            if(left<totalElements && maxHeap[maxIndex] < maxHeap[left])
            {
                maxIndex = left;
            }
            if(right < totalElements && maxHeap[maxIndex] < maxHeap[right])
            {
                maxIndex = right;
            }
            
            // otherwise, if maxIndex was indeed pos, the while loop would never terminate
            if(maxIndex == pos)
                break;
            
            swap(maxIndex, pos);
            pos = maxIndex;
        }
    }
    
    // bubble up
    public void insert(int val)
    {        
        totalElements++;
        maxHeap[totalElements-1] = val;
        bubbleUp(totalElements-1);
    }
    public void bubbleUp(int pos)
    {
        int parent = (pos-1)/2;
        while(parent >= 0 && maxHeap[parent] < maxHeap[pos])
        {
            swap(parent, pos);
            pos = parent;
            parent = (parent-1)/2;
        }
    }
    
    // bubble down
    public int delete()
    {
        int val = maxHeap[0];
        swap(totalElements-1, 0);
        totalElements--;
        bubbleDown(0);
                
        return val;
    }
    
    public void increaseKey( int pos, int val )
    {
        maxHeap[pos] = val;
        bubbleUp(pos);
    }
    
    public void decreaseKey( int pos, int val )
    {
        maxHeap[pos] = val;
        bubbleDown(pos);
    }
    
    public void deleteRandomElement( int pos, int val )
    {
        swap(totalElements-1, pos);
        totalElements--;
        bubbleDown(pos);
    }
    
    ///////// Helper methods
    public void swap(int i, int j)
    {
        int temp = maxHeap[i];
        maxHeap[i] = maxHeap[j];
        maxHeap[j] = temp;
    }
    
    public void print()
    {
        for(int i = 0;i<maxHeap.length;i++)
            System.out.print(maxHeap[i] + " ");
        System.out.println("");
    }
}
