public class binarySearch {
    public static int binary_Search(int[]nums, int target){
        int low=0; int high= nums.length-1;

        while(low<=high){
            int mid = (low+high)/2;
            if(target == nums[mid]){
                return mid;
            }else if (target<nums[mid]){
                high = mid-1;
            }else{
                low = mid+1;
            }
        }
        return -1;
    }

    public static void main(String []args){
        int[] nums = {2,4,6,8,10,12};
        int target = 12;
        System.out.println(binary_Search(nums, target));
    }
    
}
