public class FindPoisonedDuration {
    public static void main(String[] args) {

        int[] timeSeries = new int[]{1,4};
        int duration = 2;

        System.out.println(findPoisonedDuration(timeSeries, duration));

}

    public static int findPoisonedDuration(int[] timeSeries, int duration) {
        int n = timeSeries.length;
        if(n==0){
            return 0;
        }
        int ans = 0;
        for(int i=0; i<n-1;i++){
            ans = ans + Math.min(duration,timeSeries[i+1]-timeSeries[i]);
        }
        ans += duration ;
        return ans ;
    }
}
