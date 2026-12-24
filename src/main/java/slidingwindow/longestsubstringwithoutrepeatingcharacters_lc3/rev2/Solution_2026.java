package slidingwindow.longestsubstringwithoutrepeatingcharacters_lc3.rev2;

import java.util.Hashtable;

/**
 * @author aftabhassan
 *
 */
public class Solution_2026 {
    
    public static void main(String[] args) {
        Solution_2026 obj = new Solution_2026();
        
       String string = "abcdabcde";
        // String string = "abcdba";
        System.out.println(obj.lengthOfLongestSubstring(string));
    }
    
    // abcabcbb
    public int lengthOfLongestSubstring(String s) {
        Hashtable<Character, Integer> table = new Hashtable<Character, Integer>();
        int start = 0;
        int longest = 1;
        int length = 1;

        if(s == null || s.length() == 0) {
            return  0;
        }

        for(int i=0;i<s.length();i++) {
            char ch = s.charAt(i);
            
            int chLoc = table.getOrDefault(ch, -1);

            if(chLoc >= start) {
                start = chLoc + 1;
            }
            length = i-start+1;
            longest = Math.max(longest, length);
            
            table.put(ch, i);
        }

        return longest;
    }
}
