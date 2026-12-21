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
package strings.readncharactersgivenread4_lc157;

/**
 * @author aftabhassan
 *
 */
public class Copied {

}

/*
extends Reader4 {
/**
 * @param buf Destination buffer
 * @param n   Maximum number of characters to read
 * @return    The number of characters read
 */
/*
public int read(char[] buf, int n) {
    
    char[] buffer = new char[4];
    boolean endOfFile = false;
    int readBytes = 0;
    
    while (readBytes < n && !endOfFile) {
        int currReadBytes = read4(buffer);
        if (currReadBytes !=4) {
            endOfFile = true;
        }
        int length = Math.min(n - readBytes, currReadBytes);
        for (int i=0; i<length; i++) {
            buf[readBytes + i] = buffer[i];
        }
        readBytes += length;
    }
    return readBytes;
}*/