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
package linkedlist.duplicatelistwithrandompointer_ikjohnnyzhou;

/**
 * @author aftabhassan
 *
 */
public class Solution_DuringInterview_DoesNotWork
{
    //
    //   -->--->--
    //  |         | 
    //  A -> B -> C -> D
    //  |    |    | 
    //   --<-
    
    //
    //   -->--->--
    //  |         | 
    //  A -> B -> C -> D
    //  |  A'  B'|  C'  |D'
    //   --<-
    
    public static void main (String[] args) throws java.lang.Exception
    {
        System.out.println("Hello Java");
        Solution_DuringInterview_DoesNotWork obj = new Solution_DuringInterview_DoesNotWork();
        ListNode a = new ListNode('A');
        ListNode b = new ListNode('B');
        ListNode c = new ListNode('C');
        ListNode d = new ListNode('D');
       
        a.next = b;
        b.next = c;
        c.next = d;
        
        a.random = c;
        b.random = a;
        c.random = c;
        d.random = d;
        
        ListNode output = obj.duplicateList(a);
        obj.print(output);
        
    }
    
    // Testcase 1 : random node points to a node ahead of it
    // Testcase 2 : random node points to a node before it
    // Testcase 3 : random node points to a null
    // Testcase 4 : random node points to itself
    public ListNode duplicateList( ListNode head )
    {
        if(head == null)
            return null;
        
        // create intermediate
        ListNode trav = head;
        while(trav != null)
        {
            ListNode duplicate = new ListNode(Character.toLowerCase(trav.val));
            
            // trav : A
            // originalNext : B
            // duplicate : A'
            ListNode originalNext = trav.next;//A, originalNext=B 
            trav.next = duplicate;
            duplicate.next = originalNext;
            
//             System.out.println("trav == " + trav.val);
            
//             if(originalNext == null)
//                 System.out.println("originalNext ==  null");
//             else
//                 System.out.println("originalNext == " + originalNext.val);

//             if(duplicate == null)
//                 System.out.println("duplicate ==  null");
//             else
//                 System.out.println("duplicate == " + duplicate.val);

            
            //trav = originalNext;
            trav = (trav.next!=null)?trav.next.next:null;
            
//             if(trav == null)
//                 System.out.println("trav in next iteration ==  null");
//             else
//                 System.out.println("trav == " + trav.val);
//             System.out.println("");
        }
                 
        trav = head;
        while(trav != null)//D
        {            
            ListNode nextNode = trav.next;
            if(nextNode != null)
                nextNode = nextNode.next;
            
            ListNode randomNode = trav.random;//trav=B, random=A
            ListNode duplicate = trav.next;//B.next = B'
            
//             duplicate.next = nextNode.next;
            duplicate.next = (nextNode==null)?nextNode:nextNode.next;
            duplicate.random = (randomNode==null)?randomNode:randomNode.next;//B'->A'
            
            trav = nextNode;
        }
//        return head.next;
        return head;
        
//        trav = head;//A
//        ListNode output = head.next;
//        while(trav != null)            
//        {
//            ListNode nextNode = trav.next;
//            if(nextNode != null)
//                nextNode = nextNode.next;//B
//            
//            ListNode duplicate = trav.next;//A'
//            
//            trav.next = nextNode;//A->B, D->null
//            
//            if(duplicate != null)
//                duplicate.next = (nextNode==null)?null:nextNode.next;//A'->B', D'->
//            
////             trav = nextNode;
//            trav = (trav.next!=null)?trav.next.next:null;
//                
//        }
//        
//        return output;
    }
    
    public void print(ListNode head)
    {
        ListNode trav = head;
        while(trav != null)
        {
            System.out.println("trav.val == " + trav.val);
            
            if(trav.next == null)
                System.out.println("null");                
            else
                System.out.println("trav.next == " + trav.next.val);
            
            if(trav.random == null)
                System.out.println("null");                
            else
                System.out.println("trav.random == " + trav.random.val);
            
            System.out.println("");
            
            trav = trav.next;                
        }
    }
    
    static class ListNode
    {
        char val;
        ListNode next;
        ListNode random;

        @Override
        public String toString()
        {
            String currentStr = (this==null)?"null":String.valueOf(val);
            String nextStr = (this.next==null)?"null":String.valueOf(next.val);
            String randomStr = (this.random==null)?"null":String.valueOf(this.random.val);
            return String.format("%s,%s,%s", currentStr,nextStr,randomStr);
        }
        
        public ListNode(char val)
        {
            this.val = val;
            this.next= null;
            this.random= null;
        }
    }
}
