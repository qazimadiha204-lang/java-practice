class searchinrotatedsortedarray{
    public static int searchinrotatedsortedarray(int[] nums, int target) {
        int low = 0;
        int high = nums.length - 1;

        while (low <= high) {
            int mid = (low + high) / 2;

            if (nums[mid] == target) {
                return mid;
            }

            // Left hissa sorted hai kya?
            if (nums[low] <= nums[mid]) {
                // Target left hisse me hai kya?
                if (target >= nums[low] && target < nums[mid]) {
                    high = mid - 1; // left me jao
                } else {
                    low = mid + 1; // right me jao
                }
            } 
            // Nahi toh Right hissa sorted hai
            else {
                // Target right hisse me hai kya?
                if (target > nums[mid] && target <= nums[high]) {
                    low = mid + 1; // right me jao
                } else {
                    high = mid - 1; // left me jao
                }
            }
        }
        return -1;
    }

    
    
    public static void main(String[] args) {
        int nums[]={4,5,6,7,0,1,2,};
         int target=0;
         int result=search(nums,target);       
         System.out.println(result);
    }

}
