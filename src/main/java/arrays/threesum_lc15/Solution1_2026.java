package arrays.threesum_lc15;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Hashtable;
import java.util.LinkedList;
import java.util.List;

/**
 * @author aftabhassan
 *
 */
public class Solution1_2026 {
    
    public static void main(String[] args) {
        int[] nums = {-4, -1, -1, 0, 1, 2};
        
        Solution1_2026 obj = new Solution1_2026();
        
        System.out.println(obj.threeSum(nums));
    }
    
    // -4 -1 -1 0 1 2 5 5
    public List<List<Integer>> threeSum(int[] a) {
        List<List<Integer>> output = new LinkedList<List<Integer>>();
        Hashtable<Integer, Integer> table = new Hashtable<>();
        HashSet<List<Integer>> seen = new HashSet<>();

        for(int i=0;i<a.length;i++) {
            table.put(a[i], i);
        }

        for(int i=0;i<a.length;i++) {
            // if(i < (a.length-1)) {
            //     while(a[i] == a[i+1]) {
            //         i++;
            //     }
            // }

            for(int j=i+1;j<a.length;j++) {
                int key = -(a[i] + a[j]);

                int loc = table.getOrDefault(key, -1);

                if(loc > j) {
                    List<Integer> result = new LinkedList<>();
                    result.add(a[i]);result.add(a[j]);result.add(key);
                    // break;
                    
                    Collections.sort(result);
                    if(!seen.contains(result)) {
                        seen.add(result);
                        output.add(result);
                    }
                }
            }
        }

        return output;
    }
}
