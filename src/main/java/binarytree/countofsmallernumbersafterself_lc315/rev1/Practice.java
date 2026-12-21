/*
 * Solution.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package binarytree.countofsmallernumbersafterself_lc315.rev1;

import java.util.ArrayList;
import java.util.List;

/**
 * @author aftabhassan
 * int metadata;//count of number of elements smaller than this number from the elements seen so far
 * 
 * If you go left, add +1 to metadata
 * If you go right, add +metadata to answer
 */
public class Practice {
    
    TreeWithMetadata tree;
    
    public Practice() {
        tree = new TreeWithMetadata();
    }
    
    public static void main(String[] args) {
        
        Practice obj = new Practice();
        
//        int[] a = {5, 2, 6, 1};
//        int[] a = {-1, -1};
        int[] a = {5, 3, 3};
        
        System.out.println(obj.countSmaller(a));
    }
    
    public List<Integer> countSmaller(int[] nums) {
        List<Integer> output = new ArrayList<>();
        
        for(int i = nums.length-1;i>=0;i--)
            output.add(0, tree.insert(nums[i]));
        
        return output;
    }
}

class TreeWithMetadata
{
    TreeWithMetadataNode root;
    
    public TreeWithMetadata()
    {
        this.root = null;
    }
    
    public int insert(int val)
    {
        int metadata = 0;
        
        if(root == null)
        {
            root = new TreeWithMetadataNode(val);
        }
        
        else
        {
            TreeWithMetadataNode preTrav = null;
            TreeWithMetadataNode trav = root;
            while(trav != null)
            {
                preTrav = trav;
                
                if(trav.val < val)
                {
                    metadata += trav.metadata;
                    trav = trav.right;
                }
                else
                {
                    trav.metadata++;
                    trav = trav.left;
                }                
            }

            /*
             * AFTAB README : if(val <= preTrav.val) NOT if(val < preTrav.val)
             * Consider case {5, 3, 3}
             * When 5 comes in, both the 3s should be on the left side
             */
            if(val <= preTrav.val)
                preTrav.left = new TreeWithMetadataNode(val);
            else
                preTrav.right = new TreeWithMetadataNode(val);
        }
                
        return metadata;
    }
}

class TreeWithMetadataNode
{
    TreeWithMetadataNode left;
    TreeWithMetadataNode right;
    int val;
    int metadata;
    
    public TreeWithMetadataNode(int val) {
        this.val = val;
        this.metadata = 1;
        this.left = null;
        this.right = null;
    }
}
