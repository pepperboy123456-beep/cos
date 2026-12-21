/*
 * EnumExample.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package javalanguage.basics.enums;

/**
 * @author aftabhassan
 * 
 */
public class EnumUsingSwitch_2 {
    
    public enum EnumType{
        OBSTACLE, BUILDING, EMPTY_LAND;
    }
    
    public static void main(String[] args) {
        
        EnumUsingSwitch_2 obj = new EnumUsingSwitch_2();
        
        int[][] grid = { {1,0,1}, {0,1,2}, {1,2,1} };
        if( grid[0][1] == obj.getValue(EnumType.BUILDING))
            System.out.println("yes");
        else
            System.out.println("no");
        System.out.println("");
        
        if( grid[0][1] == obj.getValue(EnumType.valueOf("BUILDING")))
            System.out.println("yes");
        else
            System.out.println("no");
    }
    
    public int getValue (EnumType type)
    {
        switch(type)
        {
        case OBSTACLE:
            return 2;
        case BUILDING:
            return 1;
        case EMPTY_LAND:
            return 0;
        default:
            return -1;
        }
     }
}
