import java.util.Scanner;

public class Solution {

    public static void main(String[] args) {
            Scanner sc=new Scanner(System.in);
            System.out.println("================================");
            for(int i=0;i<3;i++){
                String si=sc.next();
                int xi=sc.nextInt();
                System.out.printf("%-15s%03d%n",si,xi);
            }
            System.out.println("================================");
    }
}