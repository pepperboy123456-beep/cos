package arrays.productofarrayexceptself_lc238.rev1;

import java.util.Arrays;

/**
 * @author aftabhassan
 *
 */
public class Solution2026Optimized {
    public static void main(String[] args) {
        Solution2026Optimized obj = new Solution2026Optimized();
        
//        int[] a = {1, 0};
        int[] a = {2, 3, 4};
        int[] output = obj.productExceptSelf(a);
        
        obj.print(output);
    }
    
    public int[] productExceptSelf(int[] a) {
        int[] output = new int[a.length];
        Arrays.fill(output, 1);

        for(int i = 1;i<a.length;i++) {
            output[i] = output[i-1] * a[i-1];
        }
        // print(output);

        int productToTheRight = 1;
        for(int i = a.length-2; i>=0; i--) {
            productToTheRight = productToTheRight * a[i+1];
            output[i] = output[i] * productToTheRight;
        }
        // print(output);

        return output;
    }

    public void print(int[] a) {
        for(int i=0;i<a.length;i++) {
            System.out.println(a[i]);
        }
    }
}
