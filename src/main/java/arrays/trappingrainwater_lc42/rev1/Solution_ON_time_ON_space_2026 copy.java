package arrays.trappingrainwater_lc42.rev1;

/**
 * @author aftabhassan
 *
 *https://leetcode.com/problems/trapping-rain-water/
 *Find the sigma of water that can be held in all holes
 *
 *W = i=0 to a.length-1 sigmaW[i] = Math.min(maxLeft from i, maxRight from i) - a[i]
 */
public class Solution_ON_time_ON_space_2026 {
    public static void main( String[] args ) {
        Solution_ON_time_ON_space_2026 obj = new Solution_ON_time_ON_space_2026();
//        int[] a = {0,1,0,2,1,0,1,3,2,1,2,1};
        // int[] a = {2, 5, 1, 3, 6, 3, 11, 9, 10, 6, 7, 8, 3, 2, 4};
        int[] a = {4, 1, 2, 0, 3};
        System.out.println( obj.trap( a ) );
    }
    
    public int trap( int[] a)
    {
        int maxLeft[] = new int[a.length];
        int maxRight[] = new int[a.length];

        for(int i=1;i<=a.length;i++) {
            if(i < a.length) {
                maxLeft[i] = Math.max(maxLeft[i-1], a[i-1]);
            }

            if(i > 1){
                maxRight[a.length-i] = Math.max(maxRight[a.length-i+1], a[a.length-i+1]);
            }
        }

        int result = 0;
        for(int i=0;i<a.length;i++) {
            result += Math.max(0, Math.min(maxLeft[i], maxRight[i]) - a[i]);
        }

        return  result;
    }
}
