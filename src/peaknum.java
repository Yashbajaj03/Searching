public class peaknum {
    public static void main(String[] args) {
        int[] nums={5,6};
        int ans=peakno(nums);
        System.out.println((ans));

    }
    static int peakno(int[] nums){
        int start=0;
        int end= nums.length-1;
        int mid1=0;
        while(start<end){
            int mid=start+(end-start)/2;
            int ind=nums[mid];
            if (ind > nums[mid+1]) {
                end=mid;

            } else if (nums[mid+1]>ind) {
                start=mid+1;

            }
            else{
                System.out.println(mid);
            }

            mid1=mid;
        }
       // return mid1;

        return nums[start];
    }
}
