package arrays.subarraysumequalsk_lc560;

import java.util.HashMap;
import java.util.Hashtable;
import java.util.Map;

public class Solution_2026 {
    public static void main(String[] args) {
        int[] nums = {1, 1, 1};
        int k = 2;

        System.out.println(new Solution_2026().subarraySum(nums, k));
    }

    public int subarraySum(int[] nums, int k) {
        Hashtable<Integer, Integer> table = new Hashtable<>();
        table.put(0, 1);
        int results = 0;

        int running  = 0;
        for(int i=0;i<nums.length;i++) {
            running += nums[i];
            
            int surplus = running - k;
            if(table.containsKey(surplus)) {
                results += table.get(surplus);
            }

            table.put(running, table.getOrDefault(running, 0) + 1);
        }

        return results;
    }
}
