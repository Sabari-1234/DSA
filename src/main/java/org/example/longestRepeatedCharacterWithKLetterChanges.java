package org.example;

public class longestRepeatedCharacterWithKLetterChanges {

    public static void main(String[] args) {
        longestRepeatedCharacterWithKLetterChanges obj = new longestRepeatedCharacterWithKLetterChanges();
        String s = "AABABBA";
        int k = 2;
        System.out.println(obj.characterReplacement(s,k));
    }
    public int characterReplacement(String s, int k) {
        int count = 0;
        for(int i = 65; i <= 90 ; i++ ){
            for(char c : s.toCharArray()){
                if(c != i){
                    count ++;
                    if(count > k){

                    }
                }
            }
        }
        return 0;
    }
}