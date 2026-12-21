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
public class EnumUsingConstructor_1 {
    
    public enum LevelType{
        HIGH (2), MEDIUM (1), LOW (0);
        
        private int level;
        
        private LevelType( int level ) {
            this.level = level;
        }
        
        public int getLevel()
        {
            return this.level;
        }
    }
    
    public static void main(String[] args) {
        // given enum constant, get value
        // HIGH - 2
        LevelType levelType = LevelType.HIGH;
        System.out.println(levelType.getLevel());
        System.out.println("");
        
        // print HIGH, MEDIUM, LOW
        for (LevelType levelType1 : LevelType.values()) {
            System.out.println(levelType1);
        }
        System.out.println("");
        
        // given enum in string format, get enum in enum format
        // "HIGH" - HIGH
        System.out.println(LevelType.valueOf("HIGH"));
        System.out.println("");
        
        // given enum in enum format, print enum in enum format 
        // HIGH - HIGH
        System.out.println(LevelType.HIGH);
        System.out.println("");
        
        // given enum in enum format, print enum in string format 
        // HIGH - "HIGH"
        System.out.println(String.valueOf(LevelType.HIGH) + "]");
        System.out.println("");
    }
}
