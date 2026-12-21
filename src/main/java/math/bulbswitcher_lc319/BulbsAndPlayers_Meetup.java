package math.bulbswitcher_lc319;
import java.util.ArrayList;

/*
 * BulbsAndPlayers.java
 * 
 * Copyright (c) 2017 by General Electric Company. All rights reserved.
 * 
 * The copyright to the computer software herein is the property of
 * General Electric Company. The software may be used and/or copied only
 * with the written permission of General Electric Company or in accordance
 * with the terms and conditions stipulated in the agreement/contract
 * under which the software has been supplied.
 */

/**
 * @author aftabhassan
 *
 */
public class BulbsAndPlayers_Meetup {
    public static void main(String[] args) {
        
        BulbsAndPlayers_Meetup obj= new BulbsAndPlayers_Meetup();
        
        int[] players = {2, 4};
        boolean[] bulbs = new boolean[11];
        
        obj.setArray(bulbs, players);
        obj.print(bulbs);
        
        System.out.println(obj.decode(bulbs));
    }
    
    public ArrayList<Integer> decode(boolean[] bulbs)
    {
        ArrayList<Integer> output = new ArrayList<>();
        
        for(int i = 1;i<=10;i++)
        {
            if(bulbs[i] == true)
            {
                output.add(i);
                for(int j = i;j<=10;j++)
                {
                    if(j%i == 0)
                        bulbs[j] = !bulbs[j];
                }
            }                    
        }
        
        return output;
    }
    
    public void setArray(boolean[] bulbs, int[] players)
    {
        for(int i = 1;i<=10;i++)
        {
            for(int j = 0;j<players.length;j++)
            {
                if(i%players[j] == 0)
                {
                    bulbs[i] = !bulbs[i];
                    break;
                }                    
            }
        }
    }
    
    public void print(boolean[] bulbs)
    {
        for(int i = 0;i<bulbs.length;i++)
            System.out.println(i + ":" + bulbs[i] + " ");
    }
}
