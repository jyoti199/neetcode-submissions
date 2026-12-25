class Solution {
    public int shipWithinDays(int[] weights, int days) {
        long start=0;
        long end=0;
        for(int i=0;i<weights.length;i++){
            start=Math.max(start,weights[i]);
            end+=weights[i];
        }
        long ans=0;
        while(start<=end){
            long mid=start+(end-start)/2;

            int count=1;
            long w=0;
            for(int i=0;i<weights.length;i++){
                w+=weights[i];

                if(w>mid){
                    count++;
                    w=0;
                    w+=weights[i];
                }
            }
            if(count<=days){
                ans=mid;
                end=mid-1;
            }
            else{
                start=mid+1;
            }
        }
        return (int) ans;
    }
}