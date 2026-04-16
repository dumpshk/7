import java.net.*;
import java.io.*;
import java.math.*;

class Receiver {

    public static void main(String[] args) throws Exception {
        Socket s = new Socket("localhost", 6000);
        DataInputStream in = new DataInputStream(s.getInputStream());
        BigInteger q = new BigInteger(in.readUTF());
        BigInteger xb = new BigInteger(in.readUTF());
        BigInteger C1 = new BigInteger(in.readUTF());
        BigInteger C2 = new BigInteger(in.readUTF());
        BigInteger sk = C1.modPow(xb, q);
        BigInteger skInv = sk.modInverse(q);
        BigInteger M = C2.multiply(skInv).mod(q);
        System.out.println("Decrypted Message = " + M);
        s.close();
    }
}