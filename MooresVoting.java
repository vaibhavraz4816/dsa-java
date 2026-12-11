public class MooresVoting {
    public static void main(String[] args) {
        int[] arr = {7,2,7,4,7,1,7,2,7};
        int n = arr.length;
        int count = 0;
        int m1 = -1;
        for(int i = 0;i<n-1;i++){
            if(count == 0){
                m1 = arr[i];
                count = 1;
            }
            else if(arr[i]==m1){
                count++;
            }
            else{
                count--;
            }
        }
        System.out.println("Potential Candidate : "+m1);
        count = 0;
        for(int num:arr){
            if(num==m1){
                count++;
            }

        }
        if(count>(n/2)){
            System.out.println("Majority Element is "+m1);
        }
        else{
            System.out.println("No Majority Element");
        }
    }
}
