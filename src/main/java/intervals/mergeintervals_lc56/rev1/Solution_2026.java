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
public class Solution_2026 {
    
    public static void main(String[] args) {
        int[][] intervals = {
            {1, 3},
            {2, 6},
            {8, 10},
            {15, 19},
            {7, 18}
        };

        Solution_2026 obj = new Solution_2026();

        int[][] result = obj.merge(intervals);
        System.out.println(Arrays.deepToString(result));
    }

    public int[][] merge(int[][] intervals) {
        ArrayList<int[]> tempOutput = new ArrayList<>();

        /*
        Before sorting
            {1, 3},
            {2, 6},
            {8, 10},
            {15, 19},
            {7, 18}

        After sorting
            {1, 3},
            {2, 6},
            {7, 18}    
            {8, 10},
            {15, 19},
        */
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));

        int start = intervals[0][0];
        int end = intervals[0][1];

        for(int i=1;i<intervals.length;i++) {
            if(intervals[i][0] <= end) {
                end = Math.max(intervals[i][1], end);
            } else {
                int[] out = new int[2]; out[0] = start; out[1] = end;
                tempOutput.add(out);

                start = intervals[i][0];
                end = intervals[i][1];
            }
        }

        int[] out = new int[2]; out[0] = start; out[1] = end;
        tempOutput.add(out);

        int[][] output = tempOutput.toArray(new int[tempOutput.size()][]);

        return output;
    }
}
