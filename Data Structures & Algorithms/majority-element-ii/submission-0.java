class Solution {
    public List<Integer> majorityElement(int[] nums) {
        List<Integer> res = new ArrayList<>();
        int n = nums.length;
        int minele = n / 3;
        HashMap<Integer , Integer > map = new HashMap<>();
        for(int e : nums){
            if(!map.containsKey(e)){
                map.put(e , 0);
            }else{
                int freq = map.get(e);
                map.put(e , freq + 1);
            }
        }
        for(int e : map.keySet()){
            if(map.get(e) >= minele){
                res.add(e);
            }
        }
        return res;
    }
}