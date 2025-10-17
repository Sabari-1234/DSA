package org.example;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        String result = predictPartyVictory("DRRD");
        System.out.println(result);
    }
    private static String predictPartyVictory(String sonate){
        ArrayList<Integer> r = new ArrayList<>();
        ArrayList<Integer> d = new ArrayList<>();
        int index = 0;
          for(char character : sonate.toCharArray()){
             if(character == 'R'){
                 r.add(index);
             }
             else {
                 d.add(index);
             }
             index++;
          }
        int rEle = 0;
        int dEle = 0;

        int rRound =0;
        int dRound =0;
        while (!r.isEmpty() && !d.isEmpty() ){
           if(((rRound == dRound) && r.get(rEle) < d.get(dEle)) || (rRound < dRound)){
               d.remove(dEle);
               rEle++;
           }
           else if((dRound == rRound && r.get(rEle) > d.get(dEle)) || (dRound < rRound) ) {
               r.remove(rEle);
               dEle++;
           }
            if(rEle >= r.size()){
                rEle = 0;
                rRound++;
            }
            if(dEle >= d.size()){
                dEle = 0;
                dRound++;
            }
        }
        if(!r.isEmpty()) return "R";
        return "D";
    }
}