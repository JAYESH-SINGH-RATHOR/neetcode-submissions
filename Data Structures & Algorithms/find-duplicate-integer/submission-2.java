class Solution {
    public int findDuplicate(int[] nums) {
       int n = nums.length;
       int freq[] = new int[n];
       for(int e : nums){
        freq[e]++;
        if(freq[e] > 1){
            return e;
        }
       }
        return -1;
    }
}
