class Solution {
    public List<List<Integer>> permute(int[] nums) {

        List<List<Integer>> result = new ArrayList<>();

        backtrack(nums, 0, result);

        return result;
        
    }

    private void backtrack(int[] arr, int index, List<List<Integer>> result){
        if(index==arr.length){

            List<Integer> current = new ArrayList<>();
            for(int num:arr){
                current.add(num);
            }
            result.add(current);
            return;
        }

        for(int i=index;i<arr.length;i++){
            swap(arr, index, i);

            backtrack(arr, index+1, result);

            swap(arr, index, i);
        }
    }

    private void swap(int[] arr, int i, int j){
        int temp=arr[i];
        arr[i]=arr[j];
        arr[j]=temp;
    }
}