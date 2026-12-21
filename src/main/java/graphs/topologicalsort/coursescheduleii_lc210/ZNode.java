/*
 * Node.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package graphs.topologicalsort.coursescheduleii_lc210;

import java.util.ArrayList;

/**
 * @author aftabhassan
 *
 */
public class ZNode {
    
    int name;
    ArrayList<ZNode> neighbors;
    boolean visited;
    
    public ZNode( int name ) {
        this.name = name;
        this.neighbors = new ArrayList<>();
        this.visited = false;
    }
    
    @Override
    public String toString()
    {
        return String.valueOf(name);
    }
}
