public class findMininRotated {
    public static int findMin(int[] nums){
        int low = 0;
        int high = nums.length-1;
        int mid = 0;
        while(low < high){
            mid = (low+high)/2;

            if(nums[mid] > nums[high]){
                low = mid+1;
            }
            else{
                high = mid;
            }
        }
        return nums[low];
    }

    public static void main(String [] args){
        int[] nums = {2, 4, 6, 7, 0, 1};
        System.out.println(findMin(nums));
    }
    
}
