package arrays.productofarrayexceptself_lc238.rev1;

import java.util.Arrays;

/**
 * @author aftabhassan
 *
 */
public class Solution2026 {
    public static void main(String[] args) {
        Solution2026 obj = new Solution2026();
        
//        int[] a = {1, 0};
        int[] a = {2, 3, 4};
        int[] output = obj.productExceptSelf(a);
        
        obj.print(output);
    }
    
    public int[] productExceptSelf(int[] a) {
        int[] output = new int[a.length];

        int[] left = new int[a.length];
        Arrays.fill(left, 1);
        
        int[] right = new int[a.length];
        Arrays.fill(right, 1);

        // for(int i = 1;i<a.length;i++) {
        //     left[i] = left[i-1] * left[i-2];
        // }
        // print(left);

        // for(int i = a.length-2; i>=0 ;i--) {
        //     right[i] = Math.max(right[i+1], 0) * a[i];
        // }
        // print(right);
           
        for(int i = 0;i<a.length-1;i++) {
            left[i+1] = left[i] * a[i];
        }

        for(int i = a.length-1; i>0; i--) {
            right[i-1] = right[i] * a[i];
        }

        for(int i=0;i<a.length;i++) {
            output[i] = left[i] * right[i];
        }

        return output;
    }

    public void print(int[] a) {
        for(int i=0;i<a.length;i++) {
            System.out.println(a[i]);
        }
    }
}
