import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Scanner;
public class CalculatorClient {

    public static void main(String[] args) {
	Scanner sc= new Scanner(System.in);
        try {
            int a = sc.nextInt();
            int b = sc.nextInt();

            URL url = new URL("http://localhost:8000/add?a=" + a + "&b=" + b);

            HttpURLConnection con = (HttpURLConnection) url.openConnection();
            con.setRequestMethod("GET");

            BufferedReader in = new BufferedReader(
                    new InputStreamReader(con.getInputStream())
            );

            String inputLine;
            StringBuffer response = new StringBuffer();

            while ((inputLine = in.readLine()) != null) {
                response.append(inputLine);
            }
            in.close();

            System.out.println("Response from Server: " + response.toString());

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
