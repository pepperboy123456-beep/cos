package arrays.jumpgame_lc55.rev2;

import java.util.Arrays;

/**
 * @author aftabhassan
 *
 */
public class Solution_2026 {
    public static void main( String[] args ) {
        Solution_2026 obj = new Solution_2026();
        
//        int[] a = {2, 0, 0};
        int[] a = {2,3,1,1,4};
//        int[] a = {100, 100, 100, 100, 100};
        System.out.println( obj.canJump( a ) );
    }
    
//    [2,3,1,1,4]
    /*
     * If you can get to the bridge, there is always a next bridge
     * But the problem is, if you can't get to the bridge at all, then you don't get a connection
     */
    public boolean canJump(int[] a) {
        int farthest = 0;

        for(int i = 0;i<a.length;i++) {
            if(farthest < i ) {
                return  false;
            }

            farthest = Math.max(farthest, a[i] + i);

            if(farthest >= (a.length-1)) {
                return  true;
            }
        }

        return  false;
    }
}
