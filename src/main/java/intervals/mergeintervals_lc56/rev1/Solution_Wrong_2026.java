package intervals.mergeintervals_lc56.rev1;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/**
 * @author aftabhassan
 *
 */
public class Solution_Wrong_2026 {
    
    public static void main(String[] args) {
        int[][] intervals = {
            {1, 3},
            {2, 6},
            {8, 10},
            {15, 19},
            {7, 18}
        };

        Solution_Wrong_2026 obj = new Solution_Wrong_2026();

        int[][] result = obj.merge(intervals);
        System.out.println(Arrays.deepToString(result));
    }

    public int[][] merge(int[][] intervals) {
        int largest = -1;
        int[][] output = new int[intervals.length][2];

        for(int i =0;i<intervals.length;i++) {
            int[] interval = intervals[i];

            largest = Math.max(largest, interval[1]);
        }

        int[] coverage = new int[largest+1];
        for(int i =0;i<intervals.length;i++) {
            int[] interval = intervals[i];

            int start = interval[0];
            int end = interval[1];
            
            for(int j=start;j<=end;j++) {
                coverage[j] = 1;
            }
        }

        int i = 0;
        int count = 0;
        while(i < coverage.length) {
            while(i < coverage.length && coverage[i] != 1) {
                i++;
            }

            int low = i;
            while(i < coverage.length && coverage[i] == 1) {
                i++;
            }
            int high = i-1;

            if(low <= high) {
                int[] out = new int[2];
                out[0] = low; out[1] = high;
                
                output[count++] = out;
            }
        }

        return output;
    }
}
