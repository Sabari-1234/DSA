package org.example;

import java.util.ArrayList;

public class IPO {
    public static void main(String[] args) {
        int k = 3, w = 0;
        int[] profits = {1,2,3}, capital = {0,1,2};
        ArrayList<Cost> costs = new ArrayList<>();
        for(int i=0; i<profits.length;i++){
            costs.add( new Cost(profits[i],capital[i]));
        }
        costs.sort((a, b) -> b.profits - a.profits);
        boolean isNothingBuyable = false;
        while (!costs.isEmpty() && !isNothingBuyable && k>0) {
            int index = 0;
            for (Cost cost : costs) {
                if (w >= cost.capital) {
                    w += cost.profits;
                    costs.remove(index);
                    break;
                }
                if(index == costs.size()-1){
                    isNothingBuyable = true;
                }
                index++;
            }
            k--;
        }
        System.out.println(w);

    }

    public static class Cost {
        int profits;
        int capital ;
        Cost(int profits,int capital){
            this.profits = profits;
            this.capital = capital;
        }
    }

}
