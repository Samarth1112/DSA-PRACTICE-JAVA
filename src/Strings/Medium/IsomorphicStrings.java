package Strings.Medium;

import java.util.HashMap;

public class IsomorphicStrings {
    public static void main(String[] args) {
        System.out.println(isIsomorphic("paper", "titjle"));
    }

    public static boolean isIsomorphic(String s, String t){
        if (s.length() != t.length()){
            return false;
        }

        HashMap<Character, Character> map1 = new HashMap<>();
        HashMap<Character, Character> map2 = new HashMap<>();

        for (int i = 0; i < s.length(); i++) {
            char ch1 = s.charAt(i);
            char ch2 = t.charAt(i);

            if (map1.containsKey(ch1) && map1.get(ch1) != ch2){
                return false;
            }
            if (map2.containsKey(ch2) && map2.get(ch2) != ch1){
                return false;
            }
        }
        return true;
    }

    public static boolean isIsomorphic2(String s, String t){
        if (s.length() != t.length()) {
            return false;
        }

        int[] sMap = new int[256];
        int[] tMap = new int[256];

        for (int i = 0; i < s.length(); i++) {
            char ch1 = s.charAt(i);
            char ch2 = t.charAt(i);

            if (sMap[ch1] != tMap[ch2]){
                return false;
            }

            sMap[ch1] = i + 1;
            tMap[ch2] = i + 1;
        }
        return true;
    }

}
