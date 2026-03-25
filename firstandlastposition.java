public class firstandlastposition {
    public static int firstPosition(int[] nums, int target){
        int low=0; 
        int high = nums.length-1;
        int mid;
        int ans = -1;
        while(low<=high){
            mid = (low+high)/2;
            if(target == nums[mid]){
                ans = mid;
                high = mid - 1;
            }else if(target<nums[mid]){
                high = mid - 1;
            }else{
                low = high + 1;
            }
        }
        return ans;
    }

    public static int lastPosition(int[] nums, int target){
        int low=0;
        int high = nums.length-1;
        int mid;
        int ans = -1;
        while(low<=high){
            mid = (low+high)/2;
            if(target == nums[mid]){
                ans = mid;
                low = mid + 1;
            }else if(target<nums[mid]){
                high = mid - 1;
            }else{
                low = high + 1;
            }
        }
        return ans;
    }

    public static void main(String []args){
        int []nums = {1, 2, 2, 2, 2, 4, 5};
        int target = 2;
        int[] result= new int[2];
        result[0]= firstPosition(nums, target);
        result[1]=lastPosition(nums, target);
        for(int i=0; i<result.length; i++){
            System.out.println(result[i]);
        }
    }
    
}
