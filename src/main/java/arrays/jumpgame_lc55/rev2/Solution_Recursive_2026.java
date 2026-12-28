package arrays.jumpgame_lc55.rev2;

import java.util.Arrays;

/**
 * @author aftabhassan
 *
 */
public class Solution_Recursive_2026 {
    public static void main( String[] args ) {
        Solution_Recursive_2026 obj = new Solution_Recursive_2026();
        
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
        if(a == null || a.length == 0) {
            return true;
        }

        int[] memo = new int[a.length];
        Arrays.fill(memo, -1);

        return  canJump(a, 0, memo);
    }
    
    public boolean canJump(int[] a, int index, int[] memo) {
        if(index < a.length && memo[index] != -1) {
            return memo[index] == 1 ? true:false;
        }

        if(index == a.length-1) {
            memo[a.length-1] = 1;
            return true;
        } else if(index >= a.length) {
            return  false;
        } else {
            for(int i =1;i<=a[index];i++) {
                boolean ret = canJump(a, index+i, memo);
                if(ret) {
                    memo[index] = 1;
                    return  true;
                } 
            }

            memo[index] = 0;
            return false;
        }
    }
}
