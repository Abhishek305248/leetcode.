class Solution {
    public void helper(int[] arr,int i,ArrayList<Integer> ans,List<List<Integer>> res){
        int n = arr.length;
        if(i >= n){
            res.add(new ArrayList<>(ans));
            return;
        }
        ans.add(arr[i]);
        helper(arr,i+1,ans,res);
        ans.remove(ans.size()-1);
        helper(arr,i+1,ans,res);
    }
    public List<List<Integer>> subsets(int[] arr) {
        List<List<Integer>> res = new ArrayList<>();
        ArrayList<Integer> ans = new ArrayList<>();
        helper(arr,0,ans,res);
        return res;
    }
}