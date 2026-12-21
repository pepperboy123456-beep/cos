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
package math.pow_lc50.rev1;

/**
 * @author aftabhassan
 * https://stackoverflow.com/questions/45341235/runtime-complexity-of-my-power-method
 */
public class Practice {
    public static void main(String[] args) {
        Practice obj = new Practice();
        
        System.out.println(obj.myPow(2, 4));
    }
    
    double myPow(double base, int pow) {
        
        // This can be added for optimization since you already know the answer, but you don't need it
        // Might as well hardcode if(base==2 and pow == 4) return 16;
//      if(base == 0 || base == 1)
//          return base;
    
      if(pow == 0)
          return 1;
      
      if(pow < 0)
          return 1/base * 1/myPow(base, (pow*-1)-1);
      
      if(pow %2 == 1)
          return base * myPow(base, pow-1);
      else
          return myPow(base*base, pow/2);
  }
}
