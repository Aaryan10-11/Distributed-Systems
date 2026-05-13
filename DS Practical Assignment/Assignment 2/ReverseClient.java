import ReverseModule.*;
import org.omg.CORBA.*;
import org.omg.CosNaming.*;

class ReverseClient {
    public static void main(String args[]) {
        try {
            ORB orb = ORB.init(args, null);

            org.omg.CORBA.Object objRef =
                orb.resolve_initial_references("NameService");
            NamingContextExt ncRef =
                NamingContextExtHelper.narrow(objRef);

            Reverse reverseObj = ReverseHelper.narrow(
                ncRef.resolve_str("ReverseService"));

            String input = "Distributed System";

            String result = reverseObj.reverse_string(input);

            System.out.println("Original String: " + input);
            System.out.println("Reversed String: " + result);

        } catch (Exception e) {
            System.out.println("Error: " + e);
        }
    }
}
