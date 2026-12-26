package LeetCode_Question.Easy;

import java.util.*;
public class ToggleLightBulbs {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        List<Integer> ans=new ArrayList<>();
        Map<Integer,Boolean> check=new HashMap<>();
        for(int i=0;i<bulbs.size();i++){
            if(!check.containsKey(bulbs.get(i))){
                check.put(bulbs.get(i),true);
            }
            else{
                check.put(bulbs.get(i),!check.get(bulbs.get(i)));
            }
        }
        for(Map.Entry<Integer,Boolean> el:check.entrySet()){
            if(el.getValue()==true){
                ans.add(el.getKey());
            }
        }

        Collections.sort(ans);
        return ans;
    }
}
