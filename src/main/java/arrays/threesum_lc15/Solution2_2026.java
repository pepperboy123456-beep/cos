package arrays.threesum_lc15;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;

/**
 * @author aftabhassan
 *
 */
public class Solution2_2026 {
    
    public static void main(String[] args) {
        int[] nums = {-4, -1, -1, 0, 1, 2};
        
        Solution2_2026 obj = new Solution2_2026();
        
        System.out.println(obj.threeSum(nums));
    }
    
    // -4 -1 -1 0 1 2 5 5
    public List<List<Integer>> threeSum(int[] a) {
        List<List<Integer>> output = new LinkedList<List<Integer>>();

        Arrays.sort(a);

        for(int i=0;i<a.length-2;i++) {
            if(i>0 && (a[i] == a[i-1])) {
                continue;
            }

            int left = i+1;
            int right = a.length-1;

            while(left < right) {
                if(a[i] + a[left] + a[right] == 0) {
                    List<Integer> result = new LinkedList<>();
                    result.add(a[i]);result.add(a[left]);result.add(a[right]);
                    
                    output.add(result);

                    while(left < right && (a[left] == a[left+1])) {
                        left++;
                    }

                    while(left < right && (a[right] == a[right-1])) {
                        right--;
                    }

                    left++;
                    right--;
                } else if(a[i] + a[left] + a[right] < 0) {
                    left++;
                } else {
                    right--;
                }
            }
        }

        return output;
    }
}
