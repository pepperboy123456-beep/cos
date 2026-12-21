/*
 * SampleClass.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package javalanguage.basics;

/**
 * @author aftabhassan
 *
 */
public class FinalVariable {
    private final String member1;
    private final int member2;
    
    /**
     * 
     */
    public FinalVariable( final String member1, final int member2 ) {
        // TODO Auto-generated constructor stub
        this.member1 = member1;
        this.member2 = member2;
    }

    /**
     * @return the member1
     */
    public String getMember1() {
        return member1;
    }

    /**
     * @return the member2
     */
    public int getMember2() {
        return member2;
    }
    
    public void testChangeFinalValue()
    {
//        member1 = "abc";
    }
    
}
