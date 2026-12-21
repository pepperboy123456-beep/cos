/*
 * Question.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package strings.spelloutnumber.rev1;

/**
 * @author aftabhassan
 *
 */
public class GayleMethod {           
    public static void main(final String[] args) {
        GayleMethod obj = new GayleMethod();
        
        int n = 0;
//        System.out.println(n +" == " + obj.numToString(n));
//        
//        n = 5;
//        System.out.println(n +" == " + obj.numToString(n));
//
//        n = 16;
//        System.out.println(n +" == " + obj.numToString(n));
//
//        n = 50;
//        System.out.println(n +" == " + obj.numToString(n));
//
//        n = 78;
//        System.out.println(n +" == " + obj.numToString(n));
//        
//        n = 456;
//        System.out.println(n +" == " + obj.numToString(n));
//
//        n = 1000;
//        System.out.println(n +" == " + obj.numToString(n));
//
//        n = 99999;
//        System.out.println(n +" == " + obj.numToString(n));
//
//        n = 199099;
//        System.out.println(n +" == " + obj.numToString(n));
//
//        n = 10005000;
//        System.out.println(n +" == " + obj.numToString(n));
        
        n = 1123456789;
        System.out.println(n +" == " + obj.numToString(n));
    }
    
    public String numToString(int number)
    {
        String[] bigs = {"", "Thousand", "Million", "Billion"};
        if (number == 0)
        {
            return "Zero";
        }
        
        if (number < 0)
        {
            return "Negative " + numToString(-1 * number);
        }
        int count = 0;
        String str = "";
        
        while (number > 0)
        {
            if (number % 1000 != 0)
            {
                String tail = numToString100(number % 1000);
                str = tail + bigs[count] + " " + str;
            }
            number /= 1000;
            count++;
        }
        
        return str;
    }
    
    // Takes a number in the range [1,999]
    public static String numToString100(int number)
    {   
        String[] digits = {"One", "Two", "Three", "Four", "Five", "Six", "Seven", "Eight", "Nine"};
        String[] teens = {"Eleven", "Twelve", "Thirteen", "Fourteen", "Fifteen", "Sixteen", "Seventeen", "Eighteen", "Nineteen"};
        String[] tens = {"Ten", "Twenty", "Thirty", "Forty", "Fifty", "Sixty", "Seventy", "Eighty", "Ninety"};
        String str = "";
        
        /* Convert hundreds place */
        if (number >= 100)
        {
            str += digits[number / 100 - 1] + " Hundred ";
            number %= 100;
        }
        
        /* Convert tens place */
        if (number >= 11 && number <= 19)
        {
            return str + teens[number - 11] + " ";
        }
        else if (number == 10 || number >= 20)
        {
            str += tens[number / 10 - 1] + " ";
            number %= 10;
        }
        
        /* Convert ones place */
        if (number >= 1 && number <= 9)
        {
            str += digits[number - 1] + " ";
        }
        
        return str;
    }        
}
