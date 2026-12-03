class Solution {
    public List<Integer> majorityElement(int[] nums) {
        Map<Integer,Integer>map = new HashMap<>();
        for(int n:nums){
            map.merge(n, 1, Integer::sum);
        }
        List<Integer> res = new ArrayList<>();
        int t = nums.length / 3;
        for(Map.Entry<Integer,Integer>e:map.entrySet()){
            if(e.getValue()>t){
                res.add(e.getKey());
            }
        }
        return res;
    }
}
