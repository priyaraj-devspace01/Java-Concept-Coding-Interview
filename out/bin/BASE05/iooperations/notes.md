# Standard i/o 

### we can take input from multiple ways:
1- console IO
2- file IO
3- Network IO
4- Memmory IO



System.out.println()
                             // both out and err are the members of printStream class for console ouput
System.err.println()


similarly we have
System.in -> which is the member of the inputstream class for taking the user input


Stream - flow of data
types : (both are abstract class)
1) inputStream - data flow INTO the program (in)
2) outputStream - data flow OUT of program.(out, err)
   -> printStream


java IO -> stream ( stream of bytes)------- > read()
InputStream ( abstract)
1) fileInputStream
2) ByteArrayInputStream
3) BufferedInputStream
4) DataInputStream

outputStream(abstract)   ->>> write()
1) fileInputStream
2) ByteArrayInputStream
3) BufferedInputStream
4) PrintStream
