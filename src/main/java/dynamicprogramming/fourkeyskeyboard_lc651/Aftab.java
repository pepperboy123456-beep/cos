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
package dynamicprogramming.fourkeyskeyboard_lc651;

import java.util.Hashtable;

/**
 * @author aftabhassan
 *
 */
public class Aftab {
    public static void main(String[] args) {
        Aftab obj = new Aftab();
        
        System.out.println(obj.maxA(3));
    }
    
    public int maxA(int n)
    {
        Hashtable<Integer, Metadata> dp = new Hashtable<>();
        Metadata output = maxAHelper(n, dp);
        return output.count; 
    }
    public Metadata maxAHelper(int n, Hashtable<Integer, Metadata> dp)
    {        
        if(dp.containsKey(n))
            return dp.get(n);
        if(n <= 0)
        {
            System.out.println("n ==" + n);
            System.out.println("return null;");
            return null;
        }
//        if(n == 0)
//        {
//            Metadata output = new Metadata(0, "noop", 0);
//            dp.put(n, output);
//            System.out.println("n ==" + n);
//            System.out.println(output);
//            return output;
//        }            
        if(n == 1)
        {
            Metadata output = new Metadata(1, "press", 0);
            dp.put(n, output);
            System.out.println("n ==" + n);
            System.out.println(output);
            System.out.println("");
            return output;
        }
        
        Metadata press = maxAHelper(n-1, dp);
        if(press != null)
            press = new Metadata(press.count+1, "press", press.count);
        
        Metadata selectAllCopyPaste = maxAHelper(n-3, dp);
        if(selectAllCopyPaste != null)         
            selectAllCopyPaste = new Metadata(selectAllCopyPaste.count*2, "selectAllCopyPaste", selectAllCopyPaste.count);
        
        Metadata pasteAlone = maxAHelper(n-1, dp);
        if(pasteAlone != null && (pasteAlone.operation.equals("selectAllCopyPaste") || pasteAlone.operation.equals("selectAllCopyPaste")))
            pasteAlone = new Metadata(pasteAlone.count+pasteAlone.pasteCount, "pasteAlone", pasteAlone.pasteCount);
        
        if(press!=null && (selectAllCopyPaste==null || press.count >= selectAllCopyPaste.count) && (pasteAlone == null || press.count >= pasteAlone.count))
        {            
            dp.put(n, press);
            System.out.println("n ==" + n);
            System.out.println(press);
            System.out.println("");
            return press;
        }
            
        else if(selectAllCopyPaste!=null && (press==null || selectAllCopyPaste.count >= press.count) && (pasteAlone == null || selectAllCopyPaste.count >= pasteAlone.count))
        {
            dp.put(n, selectAllCopyPaste);
            System.out.println("n ==" + n);
            System.out.println(selectAllCopyPaste);
            System.out.println("");
            return selectAllCopyPaste;
        }
            
        else
        {
            dp.put(n, pasteAlone);
            System.out.println("n ==" + n);
            System.out.println(pasteAlone);
            System.out.println("");
            return pasteAlone;
        }            
    }
    class Metadata
    {
        int count;
        String operation;
        int pasteCount;

        public Metadata(int count, String operation, int pasteCount) {
            this.count = count;
            this.operation = operation;
            this.pasteCount = pasteCount;
        }
        
        @Override
        public String toString()
        {
            return "count:"+count+",operation:"+operation+",pasteCount:"+pasteCount;
        }
    }
}
