/*
 * PrivateVariable.java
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
public class PrivateVariableFactory {
    String member1;
    private int member2;
    
    /**
     * 
     */
    public PrivateVariableFactory(String member1, int member2) {
        // TODO Auto-generated constructor stub
        this.member1 = member1;
        this.member2 = member2;
    }

    /**
     * @return the member2
     */
    public int getMember2() {
        return member2;
    }

    /**
     * @param member2 the member2 to set
     */
    public void setMember2(int member2) {
        this.member2 = member2;
    }
}
