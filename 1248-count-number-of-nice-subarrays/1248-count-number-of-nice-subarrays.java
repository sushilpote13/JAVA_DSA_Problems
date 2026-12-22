class Solution {
    public int numberOfSubarrays(int[] nums, int k) {
        int low = 0;
        int n = nums.length; 
        int count = 0;
        int subArr = 0;
        // if K > n
        if(k > n){
            return 0;
        }
        
        for(int high = 0 ; high < n ; high++){
            // check if even
            if(nums[high]%2 != 0){
                count++;
            }

            // check if there are k odd number
            while(count== k){
                subArr++;
                // before shrinking the window expland it 
                int temp = high+1;
                while(temp < n && nums[temp] % 2 == 0){
                    subArr++;
                    temp++;
                }
                if(nums[low] % 2 != 0){
                    count--;
                }
                low++;
            }
        }

        return subArr;
    }
}