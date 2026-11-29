package LeetCode_Question.Medium;

import java.util.*;
public class MultiplyStrings {
    public String multiply(String num1, String num2) {

        if(num1.length()==1){
            if(num1.charAt(0)=='0') return "0";
        }
        if(num2.length()==1){
            if(num2.charAt(0)=='0') return "0";
        }

        String ans="";
        List<Integer> track=new ArrayList<>();
        int carry=0;
        int j=num2.length()-1;

        while(j>=0){

            int q=num2.length()-j-1;
            for(int i=num1.length()-1;i>=0;i--){

                if(track.size()<=q){
                    int sum=(num1.charAt(i)-'0')*(num2.charAt(j)-'0')+carry;
                    track.add(sum%10);
                    carry=sum/10;
                }
                else{
                    int sum=(num1.charAt(i)-'0')*(num2.charAt(j)-'0')+carry;
                    carry=sum/10;
                    track.set(q,track.get(q)+sum%10);

                }

                q++;
            }

            if(carry>0){
                track.add(carry);
            }
            carry=0;
            j--;
        }

        for(int el:track){
            int sum=el+carry;
            carry=sum/10;
            int a=sum%10;
            ans=(char)(a+'0')+ans;
        }

        if(carry>0){
            ans=(char)(carry+'0')+ans;
        }

        return ans;

    }
}
