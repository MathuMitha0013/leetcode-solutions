class Solution {
    public int maxSubArray(int[] nums) {
        
        int currentsum= nums[0];
        int maxsum = nums[0];


       // for loop index start from 1 because already nums[0] in currentsum        
        for(int i=1 ; i < nums.length ; i++){

            currentsum += nums[i];

          //If current sum is smaller start a new subarray (currentsum will contain negative value some case)
            if(currentsum < nums[i]){
                currentsum = nums[i];
            }

            if(currentsum > maxsum){

                maxsum = currentsum;
            }
        }
        return maxsum;
    }
}