import java.util.Scanner;
public class arrayValue {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
       int[] finalScore = new int[10];
       for(int i=0; i<10; i++) {
        System.out.print("enter the final score " + i +"; ");
        finalScore[i] = sc.nextInt();
      for(int j=0; j<10; j++) {
        System.out.println("the final score" + j + " is: " + finalScore[j]);

      }

       }

    }
}
