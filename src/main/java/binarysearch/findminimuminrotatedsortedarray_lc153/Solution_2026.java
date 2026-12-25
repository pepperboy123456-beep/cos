package binarysearch.findminimuminrotatedsortedarray_lc153;

/**
 * @author aftabhassan
 *
 */
public class Solution_2026 {
    public static void main(String[] args) {
        Solution_2026 obj = new Solution_2026();
        
        int[] a = {4, 5, 6, 7, 1, 2, 3};
        
        System.out.println(obj.findMin(a));
    }
    
    public int findMin(int[] a) {
        int low = 0;
        int high = a.length-1;

        while(low < high) {
            if(a[low] < a[high]) {
                return a[low];
            } else {
                int mid = (low+high)/2;

                if(a[low] <= a[mid]) {
                    low = mid + 1;
                } else  { // a[low] > a[mid]
                    high = mid;
                }
            }
        }

        return a[low];
    }
}
