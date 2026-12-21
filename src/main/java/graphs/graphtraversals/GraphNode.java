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
package graphs.graphtraversals;

import java.util.ArrayList;

/**
 * @author aftabhassan
 *
 */
public class GraphNode {
    public int val;
    public  ArrayList<GraphNode> neighbors;
    
    public GraphNode( int val ) {
        this.val = val;
        this.neighbors = new ArrayList<>();
    }
    
    @Override
    public String toString()
    {
        return String.valueOf(val);
    }
}
