/*
 * KSmallestIntegers.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package heap.findksmallestelementsinastream;

/**
 * @author aftabhassan
 *
 */
public class KSmallestIntegers {
 // This is the text editor interface. 
 // Anything you type or change here will be seen by the other person in real time.


 //List of integers. Find the k smallest integers in the list

    // public List<Integer> findKSmallest(int[] nums, int k)
    // {
    //  
    //     List<Integer> output = new ArrayList<Integer>();
    //     
    //     if(nums == null || nums.length == 0 )
    //         return output;
    //         
    //     PriorityQueue<Integer> maxHeap = new PriorityQueue<>(k, new Comparator<Integer>(){
    //     {
    //         @Override
    //         public int compare(Integer num1, Integer num2)
    //         {
    //             return num2-num1;
    //         }
    //     }
    //         
    //     // first k : k.O(log k)
    //     for(int i= 0;i<k;i++)
    //         maxHeap.add(nums[i]);
    //         
    //     // k+1 - n elements (n-k).O(Logk)
    //     for(int i = k;i<nums.length;i++)
    //     {
    //         if(nums[i] < maxHeap.peek())
    //             maxHeap.insert(nums[i]);
    //     }
    //     
    //     // convert to List
    //     while(maxHeap.size() > 0)
    //         output.add(maxHeap.poll());
    //         
    //     return output;    
    // }


 /*

  5 2 4 3 1, k = 4
  
     5
   3   4
 2
 */
}


