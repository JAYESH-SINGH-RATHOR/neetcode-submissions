class Solution {
    public boolean hasDuplicate(int[] nums) {
        int n = nums.length;
       Map<Integer , Integer> map = new HashMap<>();
       for(int e : nums){
        if(!map.containsKey(e)){
            map.put(e , 1);
        }else{
            int freq = map.get(e);
            map.put(e , freq + 1);
        }
       }
       for(int e : map.keySet()){
        if(map.get(e) > 1){
            return true;
        }
       }
        return false;
    }
}