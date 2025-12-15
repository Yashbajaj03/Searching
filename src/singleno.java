import java.util.Arrays;

public class singleno {
    public static void main(String[] args) {
        int[] nums={2,2,1};
        System.out.println(staticno(nums));

    }

    static int staticno(int[] nums){
        int start=0;
        int n=nums[start];
        for (int i = start; i < nums.length ; i++) {
            if(n==nums[i]){
                System.out.println("repeat");
                start++;
                n=nums[start];

            }
            else return n;
          //  return n;
        }
       return n;

       // return -1;
    }

}
