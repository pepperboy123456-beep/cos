package arrays.trappingrainwater_lc42.rev1;

/**
 * @author aftabhassan
 *
 *https://leetcode.com/problems/trapping-rain-water/
 *Find the sigma of water that can be held in all holes
 *
 *W = i=0 to a.length-1 sigmaW[i] = Math.min(maxLeft from i, maxRight from i) - a[i]
 */
public class Solution_2026 {
    public static void main( String[] args ) {
        Solution_2026 obj = new Solution_2026();
//        int[] a = {0,1,0,2,1,0,1,3,2,1,2,1};
        // int[] a = {2, 5, 1, 3, 6, 3, 11, 9, 10, 6, 7, 8, 3, 2, 4};
        int[] a = {4, 1, 2, 0, 3};
        System.out.println( obj.trap( a ) );
    }
    
    public int trap( int[] a)
    {
        if (a == null || a.length == 0) return 0;

        int left = 1;
        int right = a.length-2;
        int maxLeft = a[0];
        int maxRight = a[a.length - 1];

        int result = 0;
        while(left <= right) {
            
            if(maxLeft < maxRight) {
                result += Math.max(0, maxLeft - a[left]);
                
                maxLeft = Math.max(maxLeft, a[left]);
                left++;
            } else {
                result += Math.max(0, maxRight - a[right]);
                
                maxRight = Math.max(maxRight, a[right]);
                right--;
            }
        }
        
        return result;
    }
}
