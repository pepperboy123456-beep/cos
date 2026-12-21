/*
 * CopiedDriver.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package tries.designsearchautocompletesystem_lc642.rev0;

/**
 * @author aftabhassan
 *
 */
public class CopiedDriver {
    
    public static void main(String[] args) {
        /*
         * "i love you" : 5 times 
"island" : 3 times 
"ironman" : 2 times 
"i love leetcode" : 2 times 
         */
        
        String[] sentences = {"i love you","island","ironman","i love leetcode"};
        int[] count = {5, 3, 2, 2};        
        Copied obj = new Copied(sentences, count);
        
        System.out.println(obj.input('i'));
        System.out.println(obj.input(' '));
        System.out.println(obj.input('a'));
        System.out.println(obj.input('#'));
    }
}
