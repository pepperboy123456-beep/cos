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
package linkedlist.flatteningalinkedlist.rev1;

/**
 * @author aftabhassan
 *
 */
public class Practice
{
    LinkedListNode head;
 
    public static void main(String args[])
    {
        Practice obj = new Practice();
 
//        /*
//            5 -> 10 -> 19 -> 28
//            |    |     |     |
//            7    20    22    35
//            |          |     |
//            8          50    40
//            |                |
//            30               45
//        */
//        obj.head = new LinkedListNode(5);
//        obj.head.down = new LinkedListNode(7);
//        obj.head.down.down = new LinkedListNode(8);
//        obj.head.down.down.down = new LinkedListNode(30);
// 
//        obj.head.right = new LinkedListNode(10);
//        obj.head.right.down = new LinkedListNode(20);
// 
//        obj.head.right.right = new LinkedListNode(19);
//        obj.head.right.right.down = new LinkedListNode(22);
//        obj.head.right.right.down.down = new LinkedListNode(50);
// 
//        obj.head.right.right.right = new LinkedListNode(28);
//        obj.head.right.right.right.down = new LinkedListNode(35);
//        obj.head.right.right.right.down.down = new LinkedListNode(40);
//        obj.head.right.right.right.down.down.down = new LinkedListNode(45);
        
//        /*
//        1 -> 4
//        |    |
//        2    5
//        |
//        3
//    */
//        obj.head = new LinkedListNode(1);
//        obj.head.down = new LinkedListNode(2);
//        obj.head.down.down = new LinkedListNode(3);
//    
//        obj.head.right = new LinkedListNode(4);
//        obj.head.right.down = new LinkedListNode(5);
        
        /*
        1 -> 2
        |    |
        4    3
        |
        5
    */
        obj.head = new LinkedListNode(1);
        obj.head.down = new LinkedListNode(4);
        obj.head.down.down = new LinkedListNode(5);
    
        obj.head.right = new LinkedListNode(2);
        obj.head.right.down = new LinkedListNode(3);
    
        LinkedListNode output = obj.flatten(obj.head);
        obj.printList(output);
    }
    
    /*
    5 -> 10 -> 19 -> 28
    |    |     |     |
    7    20    22    35
    |          |     |
    8          50    40
    |                |
    30               45
     */
    public LinkedListNode flatten(LinkedListNode root)
    {
        if(root == null)
            return null;
        
        LinkedListNode output = root;
        LinkedListNode next = root.right;
        while(next != null)
        {
            output = flattenHelper(output, next);
            next = next.right;
        }
        
        return output;
    }
    public LinkedListNode flattenHelper(LinkedListNode node1, LinkedListNode node2)
    {
        LinkedListNode output = null;
        LinkedListNode outputHead = null;
        while(node1!= null && node2 != null)
        {
            if(node1.data < node2.data)
            {
                if(output == null)
                {
                    output = node1;
                    outputHead = output;
                }
                else
                {
                    output.down = node1;
                    output = output.down;
                }
                    
                node1 = node1.down;
            }
            else
            {
                if(output == null)
                {
                    output = node2;
                    outputHead = output;
                }
                else
                {
                    output.down = node2;
                    output = output.down;
                }
                    
                node2 = node2.down;
            }
        }
        
        if(node1!=null)
            output.down = node1;
        if(node2!=null)
            output.down = node2;
        return outputHead;
    }
 
    void printList(LinkedListNode head)
    {
        LinkedListNode temp = head;
        while (temp != null)
        {
            System.out.print(temp.data + " ");
            temp = temp.down;
        }
        System.out.println();
    }
}

class LinkedListNode
{
    int data;
    LinkedListNode right, down;
    LinkedListNode(int data)
    {
        this.data = data;
        right = null;
        down = null;
    }
    
    @Override
    public String toString()
    {
//        return "[val:"+this.data + "right:"+this.right.data + "down:"+this.down.data+"]";
        return String.valueOf(this.data);
    }
}
