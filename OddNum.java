import java.util.*;

public class OddNum {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int count=0;
        for (int i=0;i<6;i++) {
            int n=sc.nextInt();
            if (n%2!=0) {
                count++;
            }
        }
        System.out.println(count);
    }
}