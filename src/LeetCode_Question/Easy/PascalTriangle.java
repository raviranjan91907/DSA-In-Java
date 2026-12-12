package LeetCode_Question.Easy;

/*
118. Pascal's Triangle
 */

import java.util.*;

public class PascalTriangle {
    public List<List<Integer>> generate(int numRows) {
        List<List<Integer>> ans=new ArrayList<>();

        for(int j=1;j<=numRows;j++){

            List<Integer> temp=new ArrayList<>();
            temp.add(1);
            long res=1;

            for(int i=1;i<j;i++){
                res=res*(j-i);
                res=res/i;
                temp.add((int)res);
            }

            ans.add(temp);
        }

        return ans;
    }
}
