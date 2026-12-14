package BASE05.iooperations;
import java.io.*;

public class Class01IOOperationsBasics {
    public static void main(String[] args)  throws IOException{
        // System.out.println("apple");



        //---------------------------------------------------------------------------------------------------------------
        // similarly for input we can use the read() method of inputStream class 
        // int x = System.in.read();
        // System.out.println((char)x); //a

        // but if we pass "apple" it only print a because
          // the limitation of read is it can only read upto 1 byte of data
        //   since we are providing a word where is a is only 1 byte data as steams flow byte byte it ignores after a as OS buffer
        // [h][e][l][l][o][\n] --- replaces with their ASCII values
        // but if we want to call all of them we have loop over them

        // then java got  another class Reader()
                // i ) BufferedReader  ( it reads the stream of characters instead of byte from os buffer, and give to program when required)
                // ii) InputStreamReader
                ///iii) FileReader
                /// keyboard - OS buffer -> Java Buffer -> program
                

                // bufferedReader isn't compatible with inputStream
                // then we have the class , inputStreamReader()        
                
                // byte strean -> character stream

                // InputStreamReader input = new InputStreamReader(System.in);
                // BufferedReader bf = new BufferedReader(input);

                // also we can do it
                 BufferedReader bf = new BufferedReader(new InputStreamReader(System.in));
                String s = bf.readLine();
                System.out.println(s);

                /*
                flow 
                1. abc
                2. os buffer ( 65,66,67)
                3. system.in(inputstream) receive bytes
                4. inputstreamreader -> stream of bytes to stream of characters
                  ('a','b','c')
                5. bufferedReader - readLine- abc - s
                6. print = abc*/



                // --------------------Limitation of BufferReader
                // String s2  = bf.readLine();
                // int i = Integer.parseInt(s2);


                // then we have Scanner to simplify this process so we dont need to cast everytime
                // and also provided the utility method which is inside the util package

                // Scanner sc  = new Scanner(System.in);

                // it basically a wrapper around BufferedReader but slow as compare to bufferReader
                // since it uses several optimizations like tokenizations,regex and all
                



            

                
    }
    
}
