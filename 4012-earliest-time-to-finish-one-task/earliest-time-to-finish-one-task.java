class Solution {
    public int earliestTime(int[][] tasks) {
        int mini=0;
        for(int i=0;i<tasks.length;i++)
        {
            mini=tasks[i][0]+tasks[i][1];
            break;
        }
        for(int i=1;i<tasks.length;i++)
        {
            int sum=tasks[i][0]+tasks[i][1];
            if(mini>sum)
            {
                mini=sum;
            }
        }
        return mini;
    }
}