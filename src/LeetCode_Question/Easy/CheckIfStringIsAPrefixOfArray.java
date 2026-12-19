package LeetCode_Question.Easy;

public class CheckIfStringIsAPrefixOfArray {
    public boolean isPrefixString(String s, String[] words) {
        String check="";

        for(int i=0;i<words.length;i++){
            check+=words[i];
            if(s.equals(check)) return true;

        }


        return false;
    }
}
