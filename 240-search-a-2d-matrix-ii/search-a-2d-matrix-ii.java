class Solution {
    public boolean searchMatrix(int[][] arr, int target) {
        int row = 0;
        int n = arr.length;
        int m = arr[0].length;
        int col = m -1;
        while(row < n && col >= 0){
            if(arr[row][col] == target) return true;
            else if(arr[row][col]<target) row++;
            else col--;
        }
        return false;
    }
}