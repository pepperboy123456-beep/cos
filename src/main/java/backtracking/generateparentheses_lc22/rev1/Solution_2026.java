package backtracking.generateparentheses_lc22.rev1;

import java.util.ArrayList;
import java.util.List;

/**
 * @author aftabhassan
 *
 */
public class Solution_2026 {
    public static void main(String[] args) {
        
        Solution_2026 obj = new Solution_2026();
        
        System.out.println(obj.generateParenthesis(2));
    }
    
    public List<String> generateParenthesis( int n ) {
        return generateParenthesis(n, n, "", new ArrayList<>());
    }

    public List<String> generateParenthesis( int left, int right, String str, List<String> output  ) {
        if(left == 0 && right == 0) {
            output.add(str);
            return output;
        }

        if(left > 0) {
            generateParenthesis(left-1, right, str + "(", output);
        }

        if(right > left) {
            generateParenthesis(left, right-1, str + ")", output);
        }

        return output;
    }
}


