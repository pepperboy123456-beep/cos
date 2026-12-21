/*
 * PassByReference_Value.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package javalanguage.basics;

/**
 * @author aftabhassan
 * Summary : TreeNode, array etc are pass by reference as long as you don't create a "new", or are accessing different
 * addresses.
 * In that case, you would have to put it inside a container, such as a single element array. Think int*
 * 
 */
public class PassByReference_Value {
    public static void main(String[] args) {
        PassByReference_Value obj = new PassByReference_Value();
        
        // Testing By value
        System.out.print("Testing By value : ");
        obj.testByValue(new TreeNode(0), 0);
        System.out.println("");
                
        // Testing By reference
        System.out.print("Testing By reference1 : ");
        TreeNode[] arrayRoot = new TreeNode[1];
        arrayRoot[0] = new TreeNode(0);
        obj.testByReference1(arrayRoot, 0);
        System.out.println("");
        
        System.out.print("Testing By reference2 : ");
        obj.testByReference2(new TreeNode(0), 0);
        System.out.println("");
    }
    
    // By value
    public void testByValue( TreeNode root, int i)
    {
        if(i == 5)
            return;
        
        System.out.print(root.a + " ");
        testByValue(new TreeNode(root.a+1), i+1);
        System.out.print(root.a + " ");
    }
    
    // 2 Methods to achieve By reference
    // Method 1
    public void testByReference1( TreeNode[] arrayRoot, int i)
    {
        if(i == 5)
            return;
        
        System.out.print(arrayRoot[0].a + " ");
        arrayRoot[0] = new TreeNode(arrayRoot[0].a+1);
        testByReference1(arrayRoot, i+1);
        System.out.print(arrayRoot[0].a + " ");
    }
    //Method 2
    public void testByReference2( TreeNode root, int i)
    {
        if(i == 5)
            return;
        
        System.out.print(root.a + " ");        
        root.a = root.a+1;
        testByReference2(root, i+1);
        System.out.print(root.a + " ");
    }
    
    /*
     * #include<stdio.h>

typedef struct node
{
 int a;
}TreeNode; 

int main(void)
{
 TreeNode* node = malloc(sizeof(TreeNode));
  
 test(node, 0); 

 return 0;
}

void test( TreeNode* root, int i )
{
 if(i == 5)
  return;
 
 //root = malloc(sizeof(TreeNode));
 root->a = i;

 printf("address==%p,val == %d\n",root,root->a);
 test(root, i+1);
 printf("address==%p,val == %d\n",root,root->a);
}
     */
}

class TreeNode
{
    int a;
    
    public TreeNode( int a ) {
        this.a = a;
    }
}
