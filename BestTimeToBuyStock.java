public class BestTimeToBuyStock {
    public static void main(String[] args) {
        int arr[] = {5,2,6,9,2,6,4,8};
        int profit = 0;
        int mini = arr[0];
        int n = arr.length;
        for(int i =1;i<n;i++){
            int cost = arr[i]-mini;
            profit = Math.max(profit,cost);
            mini = Math.min(mini,arr[i]);
        }
        System.out.println("Maximum Profit is When "+profit);
    }
}
