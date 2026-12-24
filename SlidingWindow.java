import java.util.Scanner;
public class SlidingWindow{
	public static void main(String args[]){
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Total Frames : ");
        int frames = sc.nextInt();
        System.out.print("Enter Window Size : ");
        int window = sc.nextInt();
        int sent = 0;
        while (sent < frames) {
            for (int i = 1; i <= window && sent < frames; i++) {
                sent++;
                System.out.println("Sending Frame " + sent);
            }
            int startAck = sent - window + 1;
            if(startAck < 1)
                startAck = 1;
            for (int i = startAck; i <= sent; i++) {
                System.out.println("ACK received for Frame " + i);
            }
            System.out.println("Window Slid\n");
        }
        System.out.println("Transmission Completed");
    }
}