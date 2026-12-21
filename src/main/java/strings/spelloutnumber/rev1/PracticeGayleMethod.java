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
public class PracticeGayleMethod {           
    public static void main(final String[] args) {
        PracticeGayleMethod obj = new PracticeGayleMethod();
        
        int n = 1123456789;
        System.out.println(n +" == " + obj.convert(n));
    }
    
    public String convert(int n)
    {
        if(n == 0)
            return "Zero";
        
        String[] multiples = { "","thousand", "million", "billion" };
        int multiple = 0;
        String output = "";
        while(n > 0)
        {
            int lastThree = n%1000;//since the world standard takes everything from thousand onwards in 3 places
            
            String tail = "";
            if(lastThree != 0)
                tail = numBetween1And999BothInclusive(lastThree);
            output = tail + " " + multiples[multiple++] + " " + output;
            
            n /= 1000;//always getting the last 3 places, and adding the multiple of this to output so far
            //since we're going from right to left
            //dividing by 1000, because that is the template. Everything is something thousand, something inside
            //so you need two methods, one for splitting in thousand, and passing on to a different method, that
            // does the hundreds.
        }
        
        return output;
    }
    
    public String numBetween1And999BothInclusive(int n)
    {
        String[] ones = {"", "One", "Two", "Three", "Four", "Five", "Six", "Seven", "Eight", "Nine"};
        String[] teens = {"Eleven", "Twelve", "Thirteen", "Fourteen", "Fifteen", "Sixteen", "Seventeen", "Eighteen", "Nineteen"};
        String[] tens = {"","Ten", "Twenty", "Thirty", "Forty", "Fifty", "Sixty", "Seventy", "Eighty", "Ninety"};
        
        if(n <= 9)
            return ones[n];
        
        else if(n==10)
            return "ten";
        
        else if(n>=11 && n<=19)
            return teens[n-11];
        
        else if(n<=99)
            return tens[n/10] + numBetween1And999BothInclusive(n%10);
        
        else
            return ones[n/100] + " hundred and " + numBetween1And999BothInclusive(n%100);
    }
}






