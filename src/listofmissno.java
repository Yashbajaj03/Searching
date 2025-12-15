import java.util.ArrayList;
import java.util.List;

public class listofmissno {
    public static void main(String[] args) {
        int[] nums={4,3,2,7,8,2,3,1};
        System.out.println(missno(nums));

    }

    static List<Integer> missno(int[] nums){
        int start=0;
        List<Integer> ans=new ArrayList<>();
        while (start<nums.length){
            int correct= nums[start]-1;
            if(nums[start]!=nums[correct]){
                int temp=nums[correct];
                nums[correct]=nums[start];
                nums[start]=temp;
            }
            else {
                start++;
            }
        }


        for (int i = 0; i<nums.length; i++) {

            if(nums[i]!=i+1){
                ans.add(i+1);
            }

        }

        return ans;
    }
}
