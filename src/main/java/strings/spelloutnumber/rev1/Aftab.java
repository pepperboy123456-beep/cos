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
package strings.spelloutnumber.rev1;

/**
 * @author aftabhassan
 *
 */
public class Aftab {
    public static void main(String[] args) {
        
    }
    
    public String spellOutNumber(int n)
    {
        String str = String.valueOf(n); 
                
        return spellOutNumber(str);
    }
    
    public String spellOutNumber(String str)
    {       
        if(str.length() < 1)
            return getHardcodedLessThanTen(str);
        
        else if(str.length() < 2)
            return getHardcodedBetweenTenAndNinetyNine(Integer.valueOf(str));
        
        else if(str.length() <= 3)//999
            return getHardcodedLessThanTen(str.substring(0)) + "hundred" + spellOutNumber(str.substring(1));
        
        else if(str.length() <= 5)//99,999
            return getHardcodedLessThanTen(str.substring(0)) + "thousand" + spellOutNumber(str.substring(3));
        
        else if(str.length() < 9)//999,999,999
            return spellOutNumber(str.substring(0)) + "million" + spellOutNumber(str.substring(6));
        
        else if(str.length() < 12)//999,999,999,999
            return getHardcodedLessThanTen(str.substring(0)) + "billion" + spellOutNumber(str.substring(6));
        
        return "OutOfBounds";
    }
    
    public String getHardcodedLessThanTen(String n)
    {
        switch(n)        
        {
        case "0":
            return "zero";
        case "9":
            return "nine";
        }
        
        return "unreachable";
    }
    
    // 11-99
    public String getHardcodedBetweenTenAndNinetyNine(int n)
    {
        String output = "";
        if(n==10)
            output = "ten";
        if(n==11)
            output = "eleven";
        else if(n==12)
            output = "twelve";
        else if(n==13)
            output = "thirteen";
        else if(n==14)
            output = "fourteen";
        else if(n==15)
            output = "fifteen";
        else if(n==16)
            output = "sixteen";
        else if(n==17)
            output = "seventeen";
        else if(n==18)
            output = "eighteen";
        else if(n==19)
            output = "nineteen";
        else if(n<30)
            output = "twenty";
        else if(n<40)
            output = "thirty";
        else if(n<50)
            output = "fourty";
        else if(n<60)
            output = "fifty";
        else if(n<70)
            output = "sixty";
        else if(n<80)
            output = "seventy";
        else if(n<90)
            output = "eighty";
        else if(n<100)
            output = "ninety";
        
//        if( (n > 20) && (n%10 != 0))
//            output += getHardcodedLessThanTen(n%10);
        
        return output;
    }
}
