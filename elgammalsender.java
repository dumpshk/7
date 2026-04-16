import java.net.*;
import java.io.*;
import java.math.*;
class Sender {
    public static void main(String[] args) throws Exception {
        ServerSocket ss = new ServerSocket(6000);
        Socket s = ss.accept();
        BigInteger q = new BigInteger("23");
        BigInteger alpha = new BigInteger("5");
        BigInteger xb = new BigInteger("6");   
        BigInteger k = new BigInteger("7");    
        BigInteger M = new BigInteger("15");  
        BigInteger yb = alpha.modPow(xb, q);
        BigInteger C1 = alpha.modPow(k, q);
        BigInteger C2 = M.multiply(yb.modPow(k, q)).mod(q);
        DataOutputStream out = new DataOutputStream(s.getOutputStream());

        out.writeUTF(q.toString());
        out.writeUTF(xb.toString());
        out.writeUTF(C1.toString());
        out.writeUTF(C2.toString());

        s.close();
        ss.close();
    }
}