/*
 * StringBufferHashCode.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package strings.licensekeyformatting_lc482.rev1;

/**
 * @author aftabhassan
 *
 */
public class StringBufferHashCode {
    public static void main(String[] args) {
        StringBuffer sb = new StringBuffer();
        System.out.println(sb.hashCode());
        sb.append("123");
        System.out.println(sb.hashCode());
        sb.append("456");
        System.out.println(sb.hashCode());
        
        System.out.println("");
        
        String str = "";
        System.out.println(str.hashCode());
        str += "123";
        System.out.println(str.hashCode());
        str += "123";
        System.out.println(str.hashCode());
    }
}
