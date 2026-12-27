class Solution {
    public double findMaxAverage(int[] nums, int k) {
        
        int sum = 0 ;
        
        // First window Sum 
        for(int i =0; i < k ; i++){
            sum += nums[i];
        }

        int maxsum = sum;
   
        // Sliding Window
        for(int i = k ; i < nums.length ; i++){
            sum = sum - nums[i -k] + nums[i];
            if(sum > maxsum){
                maxsum = sum;
            }
        }
        return (double) maxsum / k;
    }
    
}