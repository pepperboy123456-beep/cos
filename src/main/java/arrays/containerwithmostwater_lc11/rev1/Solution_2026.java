package arrays.containerwithmostwater_lc11.rev1;

/**
 * @author aftabhassan
 * 
 * https://leetcode.com/problems/container-with-most-water/
 *
 */
public class Solution_2026 {
    public static void main( String[] args ) {
//        int[] a = {2, 3, 4, 2, 2, 2, 3, 2};
        int[] a = {5, 10, 1};
        
        Solution_2026 obj = new Solution_2026();
        System.out.println( obj.maxArea( a ) );
    }
    
    public int maxArea(int[] a) {
        int left = 0;
        int right = a.length-1;
        int max = 0;

        while(left < right) {
            int maxHere = Math.min(a[left], a[right]) * (right-left);
            max = Math.max(max, maxHere);

            if(a[left] < a[right]) {
                left++;
            } else {
                right--;
            }
        }

        return max;
    }
}
