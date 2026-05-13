import java.util.*;

public class TRing
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of processes: ");
        int n = sc.nextInt();

        System.out.println("\nRing formed is:");

        for(int i=0;i<n;i++)
            System.out.print("P"+i+" -> ");

        System.out.println("P0");

        int token = 0;
        int ch;

        do
        {
            System.out.println("\nCurrent Token at : P"+token);

            System.out.print("Enter sender process: ");
            int sender = sc.nextInt();

            System.out.print("Enter receiver process: ");
            int receiver = sc.nextInt();

            System.out.print("Enter data: ");
            int data = sc.nextInt();

            System.out.print("\nToken Passing : ");

            int i = token;

            while(i != sender)
            {
                System.out.print("P"+i+" -> ");
                i = (i+1)%n;
            }

            System.out.println("P"+sender);

            System.out.println("\nP"+sender+
            " enters Critical Section");

            System.out.println("P"+sender+
            " sending data : "+data);

            i = sender;

            while(i != receiver)
            {
                System.out.println(
                "Data forwarded by P"+i);

                i = (i+1)%n;
            }

            System.out.println(
            "P"+receiver+
            " received data : "+data);

            System.out.println(
            "P"+sender+
            " leaves Critical Section");

            token = (sender + 1) % n;

            System.out.println(
            "Token passed to P"+token);

            System.out.print(
            "\nDo you want to continue? (1/0): ");

            ch = sc.nextInt();

        } while(ch == 1);
    }
}
