/*
 * Recursive.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package dynamicprogramming.uniquepaths_lc62;

import java.util.Arrays;

/**
 * @author aftabhassan
 *
 */
public class IterativeDP_Optimized {
    public static void main(String[] args) {
        IterativeDP_Optimized obj = new IterativeDP_Optimized();
        
        System.out.println(obj.uniquePaths(2, 2));
    }
    
    // https://stackoverflow.com/questions/44806695/converting-a-cpp-code-snippet-to-java
    int uniquePaths(int m, int n)
    {
        if (m > n)
            return uniquePaths(n, m);
        
        int[] pre = new int[m];Arrays.fill(pre, 1);
        int[] cur = new int[n];Arrays.fill(pre, 1);

        for (int j = 1; j < n; j++)
        {
            for (int i = 1; i < m; i++)
            {
                cur[i] = cur[i - 1] + pre[i];
            }
//            swap(pre, cur);
        }
        return pre[m - 1];
    }
}

/*
 * // Example program
#include <iostream>
#include <string>

#include <iostream>
using namespace std;

int main() {
    // your code goes here
    
    int m=2;n=2;
    
    if (m > n)
    {
        vector<int> pre(m, 1);
        vector<int> cur(m, 1);
        for (int j = 1; j < n; j++) {
            for (int i = 1; i < m; i++)
                cur[i] = cur[i - 1] + pre[i];
            swap(pre, cur);
        }
    }
    else
    {
        int t = m;
        m = a;
        a = t;
        
        vector<int> pre(m, 1);
        vector<int> cur(m, 1);
        for (int j = 1; j < n; j++) {
            for (int i = 1; i < m; i++)
                cur[i] = cur[i - 1] + pre[i];
            swap(pre, cur);
        }
    }
        
        
    return 0;
}

uniquePaths
*/
