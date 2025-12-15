import java.util.ArrayList;
import java.util.List;

public class Allmiss {
    public static void main(String[] args) {
        int[] nums={4,3,2,7,8,2,3,1};
        System.out.println(miss(nums));

    }

    static List<Integer> miss(int[] nums){

        int start=0;
        while (start< nums.length){
            int correct=nums[start]-1;
            if(nums[start]!=nums[correct]){
                int temp=nums[correct];
                nums[correct]=nums[start];
                nums[start]=temp;
            }
            else {
                start++;
            }
        }
        List<Integer> ans=new ArrayList<>();
        for (int i = 0; i < nums.length; i++) {
            if(nums[i]!=i+1){
                 ans.add(nums[i]);
            }

        }
        return ans;
    }
}
