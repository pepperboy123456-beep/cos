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
public class Practice {
    public static void main(String[] args) {
        Practice obj = new Practice();
        
        System.out.println(obj.multiply("38", "193"));
    }
    
    public String multiply(String num1, String num2) {
        char[] output = new char[num1.length() + num2.length()];
        Arrays.fill(output, '0');
        
        for(int i = num1.length()-1;i>=0;i--)
        {
            int carry = 0;
            for(int j = num2.length()-1;j>=0;j--)
            {
                System.out.println((output[i + j + 1]-'0')+" + " + (num1.charAt(i) - '0') + " * " + (num2.charAt(j) - '0') + " + " + carry);
                int sum = output[i+j+1]-'0' + (num1.charAt(i)-'0') * (num2.charAt(j)-'0') + carry;
                output[i+j+1] = (char)((sum%10) + '0');
                carry = sum/10;
            }
            output[i] += carry;
            System.out.println("");
        }
        
        int i = 0;
        while(i < output.length && output[i] == '0')
            i++;
        
        if(i == output.length)
            return "0";
        return String.valueOf(Arrays.copyOfRange(output, i, output.length));
    }
}
