public class Duplicate {
    public static void main(String[] args) {
        int[] nums={3,1,3,4,2};
        System.out.println(duplicate(nums));

    }

    static int duplicate(int[] nums){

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

        for (int i = 0; i < nums.length; i++) {
            if(nums[i]!=i+1){
                return nums[i];
            }

        }
        return -1;
    }
}
