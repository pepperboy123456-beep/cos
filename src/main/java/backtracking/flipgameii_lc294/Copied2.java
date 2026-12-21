/*
 * Copied2.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package backtracking.flipgameii_lc294;

/**
 * @author aftabhassan
 *
 */
public class Copied2 {
    
    public static void main(String[] args) {
        Copied2 obj = new Copied2();
        
        System.out.println(obj.canWin("++"));
    }
    
    public boolean canWin(String s) {
        if (s == null || s.length() < 2) {
          return false;
        }
          
        for (int i = 0; i < s.length() - 1; i++) {
          if (s.startsWith("++", i)) {
            String t = s.substring(0, i) + "--" + s.substring(i + 2);
            
            if (!canWin(t)) {
              return true;
            }
          }
        }
          
        return false;
      }
}
