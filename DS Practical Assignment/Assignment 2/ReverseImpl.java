import ReverseModule.*;
import org.omg.PortableServer.*;

class ReverseImpl extends ReversePOA {

    public String reverse_string(String str) {
        StringBuffer sb = new StringBuffer(str);
        return sb.reverse().toString();
    }
}
