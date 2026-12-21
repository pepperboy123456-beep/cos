/*
 * Aftab.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package strings.multiplystrings_lc43.rev1;

import java.util.Arrays;

/**
 * @author aftabhassan
 *
 */
public class Practice2 {
    public static void main(String[] args) {
        Practice2 obj = new Practice2();
        
        System.out.println(obj.multiply("38", "193"));
    }
    
    public String multiply(String num1, String num2) {
        
        char[] output = new char[num1.length()+num2.length()];
        Arrays.fill(output, '0');//missed out this line
        
        for(int i = num1.length()-1;i>=0;i--)
        {
            int carry = 0;
            for(int j = num2.length()-1;j>=0;j--)
            {
                int sum = carry + output[i+j+1] - '0' + (num1.charAt(i)-'0')*(num2.charAt(j)-'0');
                output[i+j+1] = (char)((sum%10) + '0');//earlier has - '0'
                carry = sum/10;
            }
            output[i] += carry;//missed out the +=
        }
        
        int low = 0;
        while(low<output.length&&output[low] == '0')//forgot the low<output.length condition 
            low++;
        
        if(low==output.length)
            return "0";
        return String.valueOf(Arrays.copyOfRange(output, low, output.length));
    }
}
