/*
 * Aftab.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */
package recursion.outputcontestmatches_lc544.rev1;

import java.util.ArrayList;

/**
 * @author aftabhassan
 *
 */
public class PracticeRecursive {
    public static void main(String[] args) {
        
        PracticeRecursive obj = new PracticeRecursive();
        
        System.out.println(obj.findContestMatch(4));
    }
    
    public String findContestMatch(int n) {
        ArrayList<String> al = new ArrayList<>();
        for(int i = 1;i<=n;i++)
            al.add(String.valueOf(i));
        findContestMatch(al);

        String output = "(";
        for(int i = 0;i<al.size();i++)
            output += al.get(i) + ",";
        output = output.substring(0, output.length()-1);
        output += ")";
        return output;
    }
    
    public void findContestMatch(ArrayList<String> al)
    {
        if(al.size() == 2)
            return;
        
        ArrayList<String> temp = new ArrayList<>();
        for(int i = 0;i<al.size()/2;i++)
        {
            temp.add("("+al.get(i)+","+al.get(al.size()-1-i)+")");
        }
        
        al.clear();
        al.addAll(temp);
        if(temp.size() > 2)
            findContestMatch(al);
    }
}
