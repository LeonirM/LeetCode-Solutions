class Solution {
    private int fun(int weights[],int days,int cap){
        int load =0;
        int day = 1;
        
        for(int w : weights){
            if(load+w > cap){
                day++;
                load = w;
            }
            else{
                load+=w;
            }
       
        }
         return day;
    }
    public int shipWithinDays(int[] weights, int days) {
        int low=0;
        int high=0;
        for(int w : weights){
            low = Math.max(low,w);
            high += w;
        }

        while(low<=high){
            int mid=low+(high -low)/2;

            int daysReq = fun(weights,days,mid);

            if(daysReq <= days){
                high = mid-1;
            }
            else{
                low=mid+1;
            }
        }
        return low;
    }
}