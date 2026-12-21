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
package intervals.teemoattacking_lc495.rev1;

/**
 * @author aftabhassan
 *
 */
public class Solution {
    public static void main(String[] args) {
        
    }
    
    public int findPoisonedDuration(int[] a, int effect) {
        
        int duration = 0;
        
        int end = 0;
        for(int i = 0;i<a.length;i++)
        {
            int start = Math.max(end, a[i]);//you get to start only from here
            end = a[i] + effect;//since the bite is always at a[i]
            
            duration += (end - start);
        }
        
        return duration;
    }
}
