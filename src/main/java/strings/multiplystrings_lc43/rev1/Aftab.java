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
public class Aftab {
    public static void main(String[] args) {
        Aftab obj = new Aftab();
        
//        System.out.println((int)('1'));
//        System.out.println((char)('a'));
        
        System.out.println(obj.multiply("123", "45"));
        
//        System.out.println(Character.valueOf('a'));
//        System.out.println(String.valueOf(5)+String.valueOf(6));
//        
//        System.out.println(Integer.valueOf('a'));
//        System.out.println((int)('a'));
//        
//        String s = "1";
//        System.out.println(s.charAt(0)-'0');
//        System.out.println((int)s.charAt(0));
        
        /*
         * System.out.println("(int)'1' == " + (int)('1'));
        System.out.println("Integer.valueOf('1') == " + Integer.valueOf('1'));
        System.out.println("String.valueOf('1') == " + String.valueOf('1'));
        System.out.println("Character.valueOf('1') == " + Character.valueOf('1'));
        System.out.println("(char)('1') == " + (char)('1'));
        System.out.println("");
        
        System.out.println("(int)1 == " + (int)(1));
        System.out.println("Integer.valueOf(1) == " + Integer.valueOf(1));
        System.out.println("String.valueOf(1) == " + String.valueOf(1));
//        System.out.println("Character.valueOf(1) == " + Character.valueOf(1));
        System.out.println("(char)(1) == " + (char)(1));
        System.out.println("");
        
        System.out.println("Character.getNumericValue(c) == " + Character.getNumericValue('1') );
        System.out.println("int(c) == " + (int)('1') );
        
        System.out.println(Integer.valueOf("123"));
         */
        
    }
    
    public String multiply(String num1, String num2) {        
        char[] output = new char[num1.length()+num2.length()];
        Arrays.fill(output, '0');
        int iteration = 0;
        
        for(int j = num2.length()-1;j>=0;j--)
        {
            int sum = 0;
            int carry = 0;
            int outputIndex = num1.length()+num2.length()-1-iteration;
            for(int i = num1.length()-1;i>=0;i--)
            {
                sum = (( ((int)num1.charAt(i)-'0') * ((int)num2.charAt(j)-'0') ) + carry)%10;
                carry = (( ((int)num1.charAt(i)-'0') * ((int)num2.charAt(j)-'0') ) + carry)/10; 
                
                int finalSum = (int)output[outputIndex] - '0' + sum;
                int finalCarry = finalSum/10;
                output[outputIndex] = (char)((finalSum%10) + '0');
                
                finalSum = (int)output[outputIndex-1] - '0' + finalCarry;
                finalCarry = finalSum/10;
                output[outputIndex-1] = (char)((finalSum/10) + '0');
                outputIndex--;
            }
            
            iteration++;
        }
        
        return String.valueOf(output);
    }
}
