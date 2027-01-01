class Solution {
    public int majorityElement(int[] nums) {
        HashMap<Integer,Integer> map = new HashMap<>();
        int max = 0;
        int res = 0;
        for(int ele : nums){
            map.put(ele,map.getOrDefault(ele,0)+1);
            if(map.get(ele) > max){
                res = ele;
                max = map.get(ele);
            }
        }
        return res;
    }
}