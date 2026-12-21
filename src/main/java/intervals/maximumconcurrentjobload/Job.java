/*
 * Job.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package intervals.maximumconcurrentjobload;

/**
 * @author aftabhassan
 *
 */
public class Job
{
    int start;
    int end;
    int weight;
    
    public Job( int start, int end, int weight ) {
        this.start = start;
        this.end = end;
        this.weight = weight;
    }
    
    @Override
    public String toString()
    {
        return String.format("(%s,%s,%s)", start, end, weight);
    }
}
