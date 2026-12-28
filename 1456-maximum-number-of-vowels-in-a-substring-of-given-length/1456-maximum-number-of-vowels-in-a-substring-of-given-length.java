class Solution {
    public int maxVowels(String s, int k) {
        int count = 0  ;
        int maxcount = 0;
        
        //First WIndow 

        for (int i = 0 ;i < k ;i++){
            int ch = s.charAt(i);

            if(ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u'){
                count ++ ;
            }

        }
      //  maxcount = count ; we can also put this line alone 
      // to find max count 

        if( count > maxcount){
            maxcount = count ;
        }


       // Sliding window 

        for(int i = k ; i < s.length() ; i++){

          // To remove the previous element of window
            int oldch = s.charAt(i- k);

            if(oldch == 'a' || oldch == 'e' || oldch == 'i' || oldch == 'o' || oldch == 'u'){
                count -- ;
            }

        // To add a next element of window
            int newch = s.charAt(i);

            if(newch == 'a' || newch == 'e' || newch == 'i' || newch == 'o' || newch == 'u'){
                count ++ ;
            }

            
            if( count > maxcount){
              maxcount = count ;
             }
        }
    
        
        return maxcount ;
    }
}