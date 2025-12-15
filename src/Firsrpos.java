public class Firsrpos {
    public static void main(String[] args) {
       int[] nums={3,4,-1,1};
       //posno(nums);
        System.out.println(posno(nums));
    }

    static int posno(int[] nums){
        int n=0;
        while (n <nums.length) {
            int correct= nums[n]-1;
            if(  nums[n]>0 &&nums[n]<= nums.length && nums[n]!=nums[correct] ){
                int temp=nums[correct];
                nums[correct]=nums[n];
                nums[n]=temp;
            }
            else {
                n++;
            }

        }

        for (int i = 0; i < nums.length; i++) {
            if( nums[i]!=i+1){
                return i+1;
            }
            // return nums.length;

        }
        return nums.length+1;


    }
}
