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
package strings.addstrings_lc415.rev2;

/**
 * @author aftabhassan
 *
 */
public class PracticeGoodSolution {
    public static void main(String[] args) {
        PracticeGoodSolution obj = new PracticeGoodSolution();
        
        System.out.println(obj.addStrings("9", "999"));
    }
    
    public String addStrings(String num1, String num2) {
        
        String output = "";
        int carry = 0;
        
        int i = num1.length()-1;
        int j = num2.length()-1;
        
        while(i>=0 || j>=0 || carry!=0)
        {
            int x = (i>=0)?num1.charAt(i)-'0':0;
            int y = (j>=0)?num2.charAt(j)-'0':0;
            
            int sum = (x+y+carry)%10;            
            output = String.valueOf(sum) + output;
            
            carry = (x+y+carry)/10;
            i--;
            j--;
        }
        
        return output;
    }    
}
