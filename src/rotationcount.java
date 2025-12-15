public class rotationcount {
    public static void main(String[] args) {
        int[] nums={1,2,3};
        System.out.println(rcount(nums));
    }

    static int rcount(int[] nums){
        int ipivot=pivot(nums);
        /*int count=0;
        if(pivot==-1){
            return 0;
        }
        while(pivot>=0){
            count++;
            pivot--;
        }
        return count;*/
        return ipivot+1;
    }
    static int pivot(int[] nums){
        int start=0;
        int end= nums.length-1;
        while(start<=end){
            int mid=start+(end-start)/2;

            if ( nums[mid]>=nums[start]) {
                start=mid+1;
            }
            else {
                end=mid-1;
            }

            if( end>mid&&nums[mid]>nums[mid+1]){
                return mid;
            }
            if(mid>start&&nums[mid]<nums[mid-1]){
                return mid-1;
            }
        }
        return -1;
    }
}
