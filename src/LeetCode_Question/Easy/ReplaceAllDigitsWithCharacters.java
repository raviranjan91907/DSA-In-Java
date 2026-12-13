package LeetCode_Question.Easy;

public class ReplaceAllDigitsWithCharacters {
    public String replaceDigits(String s) {
        if(s.length()==1) return s;
        String ans="";
        for(int i=0;i<s.length();i+=2){
            ans+=s.charAt(i);
            if((i+1)<s.length()){
                int x=s.charAt(i+1)-'0';
                ans+=(char)(s.charAt(i)+x);
            }

        }
        return ans;
    }
}
