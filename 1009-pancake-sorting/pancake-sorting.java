class Solution {
    public List<Integer> pancakeSort(int[] arr) {
        List<Integer> result = new ArrayList<>();
        int n = arr.length;
        for(int i = n; i > 0; i--){
            int index = find(arr, i);
            if(index == i - 1) continue;
            if(index != 0){
                result.add(index + 1);
                flip(arr, index + 1);
            }
            result.add(i);
            flip(arr, i);
        }
        return result;
    }

    private void flip(int[] arr, int k){
        int i = 0;
        while(i < k / 2){
            int temp = arr[i];
            arr[i] = arr[k - i - 1];
            arr[k - i - 1] = temp;
            i += 1;
        }
    }

    private int find(int[] arr, int target){
        for(int i = 0; i < arr.length; i++){
            if(arr[i] == target) return i;
        }
        return -1;
    }
}