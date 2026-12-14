class Solution {
    public int[][] merge(int[][] intervals) {
        int n=intervals.length;
        Arrays.sort(intervals, (a,b) -> {
            if(a[0]!=b[0]) return Integer.compare(a[0],b[0]);
            return Integer.compare(a[1],b[1]);
        });
        List<int[]> ans=new ArrayList<>();
        for(int i=0;i<n;i++){
            // int start=intervals[i][0];
            // int end=intervals[i][1];
            if(ans.isEmpty() || intervals[i][0] > ans.get(ans.size()-1)[1]){
                ans.add(intervals[i]);
            }
            else{
                ans.get(ans.size()-1)[1]=Math.max(ans.get(ans.size()-1)[1],intervals[i][1]);
            }
            // for(int j=i+1;j<n;j++){
            //     if(intervals[j][0]<=end){
            //         end=Math.max(end,intervals[j][1]);
            //     }
            //     else{
            //         break;
            //     }
            // }
            //ans.add(new int[]{start,end});
        }
        return ans.toArray(new int[ans.size()][]);
    }
}