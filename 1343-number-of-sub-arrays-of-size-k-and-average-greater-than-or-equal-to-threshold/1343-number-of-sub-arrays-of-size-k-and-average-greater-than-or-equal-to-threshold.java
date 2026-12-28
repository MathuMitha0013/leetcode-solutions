class Solution {
    public int numOfSubarrays(int[] arr, int k, int threshold) {
        int sum =0;
        int count = 0 ;

        // First Window
        for(int i = 0 ; i < k ; i ++){
            sum += arr[i];
        }
        // Average ( sum / k >= threshold  and sum >= k * threshold are same )
        if(sum >= k * threshold){
            count++;
        }

         // Sliding Windows
        for(int i = k; i < arr.length ; i++){
            sum = sum - arr[i - k] + arr[i];
               if(sum >= k * threshold){
            count++;
             }

        }

     
        return count;
    }
}