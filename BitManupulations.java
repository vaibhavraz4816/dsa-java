import java.util.*;
public class BitManupulations {
    public static  void DecimalToBinary(int num){
        StringBuilder res = new StringBuilder();
        int temp = num;
        while(num!=0){
            int rem = num%2;
            if(rem == 1){
                res.append('1');
            }
            else{
                res.append('0');
            }
            num = num/2;
        }
        res = res.reverse();
        System.out.println("Binary of "+temp +" is "+res);
    }
    public static void BinaryToDecimal(String s){
        int n = s.length();
        int res = 0;
        int p = 0;
        for(int i = n-1;i>=0;i--){
            if(s.charAt(i)=='1'){
                res = (int) (res+Math.pow(2,p));
            }
            p++;

        }
        System.out.println("Binary of "+s +" is "+res);
    }
    public static void main(String[] args) {
        DecimalToBinary(14);
        BinaryToDecimal("1010");
    }
}
