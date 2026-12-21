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
public class EnumUsingSwitch_1 {
    
    public enum MostRecentQuestionType{
        BINARY_TREE, DP, BREADTH_FIRST_SEARCH;
    }
    
    public static void main(String[] args) {
        
        EnumUsingSwitch_1 obj = new EnumUsingSwitch_1();
        
        System.out.println( obj.getMostRecentQuestionBasedOnMostRecentQuestionType(MostRecentQuestionType.valueOf("BINARY_TREE")));
        System.out.println("");
        
        for(MostRecentQuestionType type : MostRecentQuestionType.values())
        {
            System.out.println(obj.getMostRecentQuestionBasedOnMostRecentQuestionType(type));
        }
    }
    
    public String getMostRecentQuestionBasedOnMostRecentQuestionType(MostRecentQuestionType mostRecentQuestionType)
    {
        switch(mostRecentQuestionType)
        {
        case BINARY_TREE:
            return "404. Sum of Left Leaves";
            
        case DP:
            return "198. House Robber";
            
        case BREADTH_FIRST_SEARCH:
            return "317. Shortest Distance from All Buildings";
            
        default:
            return null;
        }
    }
}
