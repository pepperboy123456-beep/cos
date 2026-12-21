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
public class Practice2 {
    public static void main(String[] args) {
        Practice2 obj = new Practice2();
        
        System.out.println(obj.addStrings("9", "999"));
    }
    
    public String addStrings(String num1, String num2) {
       String output = "";
       
       int i = num1.length()-1;
       int j = num2.length()-1;
       
       int carry = 0;
       int sum = 0;
       while(i>=0 || j>=0 || carry!=0)
       {
           int n1 = (i>=0)?(int)num1.charAt(i) - '0':0;
           int n2 = (j>=0)?(int)num2.charAt(j) - '0':0;
           sum = (n1+n2+carry)%10;
           carry = (n1+n2+carry)/10;
           
           output = (char)(sum + '0') + output;
           
           i--;
           j--;
       }
       
       return output;
    }
    
}
