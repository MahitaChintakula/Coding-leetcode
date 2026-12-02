class Solution {
    public int majorityElement(int[] nums) {
        // HashMap<Integer,Integer> hash=new HashMap<>();
        // int res=0, maj=0;
        // for(int i=0;i<nums.length;i++){
        //     hash.put(nums[i],1+hash.getOrDefault(nums[i],0));
        //     if(hash.get(nums[i])>maj){
        //         res=nums[i];
        //         maj=hash.get(nums[i]);
        //     }
        // }
        // return res;
        int count=0;
        int maj=0;
        int n=nums.length;
        for(int i=0;i<n;i++){
            if(count==0){
                count=1;
                maj=nums[i];
            }
            else if(maj==nums[i]){
                count++;
            }
            else{
                count--;
            }
        }
        int c=0;
        for(int i=0;i<n;i++){
            if(maj==nums[i]){
                c++;
            }
        }
        if(c > (n/2)){
            return maj;
        }
        return -1;
    }
}