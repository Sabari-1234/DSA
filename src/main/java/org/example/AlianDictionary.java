package org.example;

import java.util.*;

public class AlianDictionary {

    public static void main(String[] args) {
        int N = 2, K = 5;
        String[] dict = {"aa","ab"};
        System.out.println(findOrder(dict,N,K));
    }

    public static String findOrder(String [] dict, int N, int K) {
        ArrayList<Set<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < K; i++) {
            adj.add(new HashSet<>());
        }
        boolean[] used = new boolean[K];
        for(String word : dict){
            for(char letter : word.toCharArray()){
                used[letter - 'a'] = true;
            }
        }
        for(int i = 0; i < N - 1; i ++){
            String word1 = dict[i];
            String word2 = dict[i + 1];
            if (word1.isEmpty() || word2.isEmpty()) return "";
            int j = 0;
            int minLength = Math.min(word1.length(), word2.length());
            while(j < minLength && word1.charAt(j) == word2.charAt(j)){
                j++;
            }
            if(j == minLength && word1.length() > word2.length()) return "";
            if(j < minLength) {
                char char1 = word1.charAt(j);
                char char2 = word2.charAt(j);
                adj.get(char1 - 'a').add(char2 - 'a');
            }
        }

        int[] indegree = new int[K];
        for(Set<Integer> children:adj){
            for(int child : children){
                indegree[child]++;
            }
        }

        Queue<Integer> que = new LinkedList<>();

        for(int i = 0; i < K; i++){
            if(indegree[i] == 0) que.add(i);
        }
        ArrayList<Integer> res = new ArrayList<>();
        while(!que.isEmpty()){
            int top = que.remove();
            res.add(top);
            for(int ad : adj.get(top)){
                if(--indegree[ad] == 0){
                    que.add(ad);
                }
            }
        }
        if(res.size() != K) return "";
        StringBuilder result = new StringBuilder();
        for(int r : res){
            if(used[r]) result.append((char) (r + (int) 'a'));
        }
        return result.toString();
    }
}