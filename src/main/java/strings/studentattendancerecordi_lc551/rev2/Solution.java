/*
 * Solution.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package strings.studentattendancerecordi_lc551.rev2;

/**
 * @author aftabhassan
 *
 */
public class Solution {
    
    public static void main(String[] args) {
        String s = "PPALLP";
        
        Solution obj = new Solution();
        
        System.out.println(obj.checkRecord(s));
    }
    
    public boolean checkRecord(String s) {
        int absentCount = 0;
        for(int i = 0;i<s.length();i++)
        {
            if(s.charAt(i) == 'A')
                absentCount++;
            
            if(i < (s.length()-2) && s.charAt(i) == 'L' && s.charAt(i+1) == 'L' && s.charAt(i+2) == 'L')
                return false;
        }
        
        return absentCount<=1;
    }
}
