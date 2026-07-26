import java.io.*;

class BufferedIoX
{
    public static void main(String A[]) throws IOException
    {
        BufferedReader bobj = new BufferedReader(new InputStreamReader(System.in));

        System.out.println("Enter your name: ");
        String name  = bobj.readLine(); // cheaked exception

        System.out.println("Hello"+name);
    }
}
