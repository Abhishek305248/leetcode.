class Solution {
    public boolean binarySearch(int[] arr,int target){
        int n = arr.length;
        int low = 0;
        int high = n-1;
        while(low<=high){
            int mid = (low + high)/2;
            if(arr[mid] == target) return true;
            else if(arr[mid] < target) low = mid + 1;
            else high = mid - 1;
        }
        return false;
    }
    public boolean searchMatrix(int[][] arr, int target) {
        for(int i=0;i<arr.length;i++){
            if(binarySearch(arr[i],target)) return true;
        }
        return false;
    }
}