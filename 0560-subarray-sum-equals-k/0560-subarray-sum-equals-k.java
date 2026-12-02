class Solution {
    public int subarraySum(int[] nums, int k) {
        HashMap<Integer, Integer> sub=new HashMap<>();
        sub.put(0,1);
        int sum=0;
        int count=0;
        for(int i=0;i<nums.length;i++){
            sum+=nums[i];
            int eq=sum-k;
            if(sub.containsKey(eq)){
                count+=sub.get(eq);
            }
            sub.put(sum, sub.getOrDefault(sum,0)+1);
        }
        return count;
    }
}