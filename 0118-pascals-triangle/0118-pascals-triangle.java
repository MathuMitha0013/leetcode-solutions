class Solution {
    public List<List<Integer>> generate(int numRows) {

        // Result to store entire pascal traingle
        //List<Integer>  - to store one row
        //List<List<Integer>> - to store multiple rows

        List<List<Integer>> result = new ArrayList<>();

        for(int i = 0 ; i <numRows ; i++){

            List<Integer> row = new ArrayList<>();

            for(int j = 0 ; j <= i ; j++){

                if(j == 0 || j == i ){
                    row.add(1);
                }

                else{
                   
                   int sum = result.get(i-1).get(j-1) + result.get(i - 1).get(j);
                    row.add(sum);
                }
            }
             
             // to add all the rows in result
             result.add(row);
        }
        
        return result;
    }
}