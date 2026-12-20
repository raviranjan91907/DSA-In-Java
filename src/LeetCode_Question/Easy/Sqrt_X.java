package LeetCode_Question.Easy;

public class Sqrt_X {
    public int mySqrt(int x) {

        long i=1;
        long j=x;
        long mid=i+(j-i)/2;
        while(i<=j){
            mid=i+(j-i)/2;
            if((long)(mid*mid)==x) return (int)mid;
            else if((long)(mid*mid)>x){
                j=mid-1;
            }
            else{
                i=mid+1;
            }
        }
        return (int)j;
    }
}
