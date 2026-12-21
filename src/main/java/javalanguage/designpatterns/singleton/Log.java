/*
 * Singleton.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package javalanguage.designpatterns.singleton;

/**
 * @author aftabhassan
 *
 */
public class Log {
    
    public static Log instance;
    
    private Log()
    {
        
    }
    
    public static Log getInstance()
    {
        if(instance == null)
            instance = new Log();
        return instance;
    }
    
    public void write()
    {
        System.out.println("write called at " + System.currentTimeMillis());
    }
}
