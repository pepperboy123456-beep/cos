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
package backtracking.flipgameii_lc294;

/**
 * @author aftabhassan
 *
 */
public class RemoveFromEndGame {
    public static void main(String[] args) {
        RemoveFromEndGame obj = new RemoveFromEndGame();
        
        int[] a = { 1,23 ,11,12,12,43,23,100,43,43,43};
        System.out.println(obj.maxAmount( a ));
        System.out.println("done");
    }
    
    public int maxAmount(int[] a) {
        return maxAmount(a, 0, 0, a.length-1);
    }
    
    public int maxAmount(int[] a, int turn, int low, int high) {
        
        if(low > high)
            return 0;
        
        if(turn %2 == 0)/* my chance - I do my best, so max */
        {
            int left = a[low] + maxAmount(a, turn+1, low+1, high);
            int right = a[high] + maxAmount(a, turn+1, low, high-1);
            return Math.max(left, right);
        }
        else/* opponent's chance - expect the worst, so min
        you basically execute our turn thinking the worst has happened */
        {
            int left = maxAmount(a, turn+1, low+1, high);
            int right = maxAmount(a, turn+1, low, high-1);
            return Math.min(left, right);
        }
    }
}
