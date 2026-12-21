/*
 * Copied.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package strings.strobogrammaticnumber_lc246.rev2;

/**
 * @author aftabhassan
 *
 */
public class Copied {
    public static void main(String[] args) {
        Copied obj = new Copied();
        
        System.out.println(obj.isStrobogrammatic("818"));
    }
    
    public boolean isStrobogrammatic(String num) {
        for (int i=0, j=num.length()-1; i <= j; i++, j--)
            if (!"00 11 88 69 96".contains(num.charAt(i) + "" + num.charAt(j)))
                return false;
        return true;
    }
}
