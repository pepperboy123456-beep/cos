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
package backtracking.binarywatch_lc401.rev1;

import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * @author aftabhassan
 *
 */
public class Aftab {
    public static void main(String[] args) {
        Aftab obj = new Aftab();
        
        System.out.println(obj.readBinaryWatch(2));
    }
    
    public List<String> readBinaryWatch(int num) {
        
        int[] temp = new int[10];
        List<String> output = new ArrayList<>();
        
        readBinaryWatch(temp, 0, num, 0, output);
        Collections.sort(output);
 
        return output;
    }
    
    public void readBinaryWatch(int[] temp, int k, int n, int start, List<String> output)
    {
        if(k == n)
        {
            String rec = convertArrayToInteger(temp);
            if(!rec.equals(""))
                output.add(rec);
        }
           
        for(int i = start;i<temp.length;i++)
        {
            temp[i] = 1;
            readBinaryWatch(temp, k+1, n, i+1, output);
            temp[i] = 0;
        }
            
    }
    
    public String convertArrayToInteger( int[] a)
    {
        int hour = 0;
        for(int i = 3;i>=0;i--)
        {
            if(a[i] == 1)
                hour += Math.pow(2, 3-i);
        }
        
        int minute = 0;
        for(int i = a.length-1;i>3;i--)
        {
            if(a[i] == 1)
                minute += Math.pow(2, a.length-1-i);
        }
        
        if(hour>=12 || minute>=60)
            return "";
        return String.format("%s:%s", hour, new DecimalFormat("00").format(minute));
    }
}
