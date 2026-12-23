class Solution {
    public List<List<Integer>> generate(int numRows) {
        //First create a result variable of return type
        List<List<Integer>> result = new ArrayList<>();
        for(int i=0;i<numRows;i++){
            List<Integer> currentRow = new ArrayList<>();
            currentRow.add(1);
            for(int j=1;j<i;j++){
                List<Integer> prevRow = result.get(i-1);
                int sum = prevRow.get(j-1)+prevRow.get(j);
                currentRow.add(sum);
            }
            if(i>0){
                currentRow.add(1);
            }

            result.add(currentRow);
        }
        return result;
    }
}