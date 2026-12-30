package ImportantConceptLearnFromQuestions;

import java.util.*;
public class IsomorphicStrings {
    public boolean isIsomorphic(String s, String t) {
        if(s.length()!=t.length()) return false;

        Map<Character,Integer> charS=new HashMap<>();
        Map<Character,Integer> charT=new HashMap<>();

        for(int i=0;i<s.length();i++){
            if(!charS.containsKey(s.charAt(i))) charS.put(s.charAt(i),i);

            if(!charT.containsKey(t.charAt(i))) charT.put(t.charAt(i),i);

            if (!charS.get(s.charAt(i)).equals(charT.get(t.charAt(i)))) return false;

        }
        return true;
    }
}

