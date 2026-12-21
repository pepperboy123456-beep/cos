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
package graphs.findifconnectionexistsatdegree123_ikmock;

/**
 * @author aftabhassan
 *
 */
public class Solution {

}
/*
We want to design a distributed graph routing systemm that solves the following APIs
API1 (int a, int b) returns true if a and b are connected to each other , 1 degree of seperation
API2 (int a, int b)  returns true if a and b are seperated by a degree of 2
API3 (int a, int b) returns true if seperated by degree 3

In our disposal, we have an API getConnections(int n) that retruns adjacency list of n in sorted order

all vertices in the graph are integer ids, social graph, undirected

lets first solve for a single server case and then move to a distributed systems solution

// O(log.n)
public boolean API1 (int a, int b)
{
 ArrayList<Integer> aNeighbors =  getConnections(a);
 int position = Arrays.binarySearch(aNeighbors, b);
 if(position >= 0)
  return true;
 return false;
}

//  / Y->C
// A<->X<->B
// (A,C)
public boolean API2 (int a, int b)
{
 ArrayList<Integer> aNeighbors =  getConnections(a);
 ArrayList<Integer> bNeighbors =  getConnections(b);
 //1 4 5 6 : i
 //2 3     : j
 for(int i = 0;i<Math.min(aNeighbors.size(), bNeighbors.size(); i++)
 {
  if(
 }
 return false;
   
 for every neighrbor nb of a
 {
  if(nb is present in neighbor of b)
   return true; 
 }
 return false; 
}
public boolean API2 (int a, int b)
{
 Queue<Integer> toDo = new LinkedList<>();
 HashSet<Integer> visited = new HashSet<>();
 toDo.add(a);visited.add(a);
 int count = 0;
 Integer node = toDo.poll();
 ArrayList<Integer> neighbors =  getConnections(a);
 for(int i = 0;i<neighbors.size();i++)
 {
  Integer neighbor = neighbors.get(i);
  if(!visited.contains(neighbor))
  {
   toDo.add(neighbor);
   visited.add(neighbor);
  }
 }
 
 // time : n.log n| O(n)
 // space: n      | O(1)
 for(int i = 0;i<visited.size();i++)
 {
  if(API1(visited.get(i), b))
   return true;
  return false; 
 }   
}

// A<->X<->C<->B
// n2
// a -> 1, 4, 5
// b -> 2, 3, 6
public boolean API3 (int a, int b)
{

}



           serverAsia    serverAmerica    serverAfrica
               asia1       america1        africa1
               asia2       america2        africa2

              asia1 -> neighbors
              africa1 -> neighbors



1 -> [ 3, 6, 9, 10, 15, 20, 25]

2-> [4, 7, 10, 25, 30]

3-> [1, 15, 23, 40]

1-10, 11-20, 21-30, 31-40

Partition1
1->[3, 6, 9, 10]
2->[4,7, 10]
3->[1]

Partition2
1->[15, 20]
2->[]
3->[15, 23, 40]

Partition3
1->[25, 30]
2->[4,7, 10]
3->[1]

6508611052
horizotnal : divide key set into multiple partitions
vertical   : all keys present in each partition, but some values present, some not. 
For a k-v store, horizontal is best
But here, since there are multiple values, vertical is good
First think of single server, then make it distributed - think horizontal/vertical partition, and then think about replication
Horizontal can be range/hash/key-ranges
*/
