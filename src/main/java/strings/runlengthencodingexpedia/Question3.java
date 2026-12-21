/*
 * Question1.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package strings.runlengthencodingexpedia;

/**
 * @author aftabhassan
 *
 */
public class Question3 {
    public static void main(String[] args) {
        Question3 obj = new Question3();
        
//        String line = "40 40 40 40 29 29 29 29 29 29 29 29 57 57 92 92 92 92 92 86 86 86 86 86 86 86 86 86 86";
        String line = "7";
        obj.printCompressed(line);
    }
    
    public void printCompressed(String line)
    {
        String[] nums = line.split(" ");
        int count = 1;
        int num = Integer.valueOf(nums[0]);
        String output = ""; 
        for(int i = 1;i<nums.length;i++)
        {
            if(!nums[i].equals(nums[i-1]))
            {
                output += String.valueOf(count);
                output += " ";
                output += String.valueOf(num);
                output += " ";
                num = Integer.valueOf(nums[i]);
                count = 1;
            }
            else
                count++;
        }
        output += String.valueOf(count);
        output += " ";
        output += String.valueOf(num);
        output += " ";
        System.out.println(output);
    }
}
