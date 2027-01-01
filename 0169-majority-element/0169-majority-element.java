class Solution {
    public int majorityElement(int[] nums) {
        
        HashMap<Integer, Integer> map = new HashMap<>();

        for(int i =  0 ; i < nums.length; i++){
            int current_num = nums[i];
         
        // Check whether number already exists
           if(map.containsKey(current_num)){
               
               // Increase frequency by 1
               map.put(current_num , map.get(current_num) + 1);
           }
      
                // First occurrence: frequency = 1
           else{
            map.put(current_num, 1);
           }

           if(map.get(current_num) > nums.length / 2){
            return current_num ;
           }


        }

        return -1 ;
      
    }
}