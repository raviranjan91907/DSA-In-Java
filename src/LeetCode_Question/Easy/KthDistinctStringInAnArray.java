package LeetCode_Question.Easy;

import java.util.*;
public class KthDistinctStringInAnArray {
    public String kthDistinct(String[] arr, int k) {
        Map<String,Integer> temp=new HashMap<>();

        for(int i=0;i<arr.length;i++){
            if(temp.containsKey(arr[i])) temp.put(arr[i],temp.get(arr[i])+1);
            else temp.put(arr[i],1);
        }
        int count=1;
        for(int i=0;i<arr.length;i++){
            if(temp.get(arr[i])==1){
                if(count==k) return arr[i];
                count++;
            }

        }
        return "";
    }
}
