package LeetCode_Question.Easy;

public class MergeSortedArray {
    public void merge(int[] nums1, int m, int[] nums2, int n) {

        int i=m-1;
        int j=n-1;
        int k=n+m-1;

        while(i>=0 && j>=0){
            if(nums1[i]>=nums2[j]){
                nums1[k]=nums1[i];
                nums1[i]=Integer.MIN_VALUE;
                i--;
            }
            else{
                nums1[k]=nums2[j];
                j--;
            }
            k--;
        }
        System.out.println(i+" "+j+" "+k);
        if(j>=0){
            for(int q=j;q>=0;q--){
                nums1[k]=nums2[q];
                k--;
            }
        }
    }
}
