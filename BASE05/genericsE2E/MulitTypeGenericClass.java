package BASE05.genericsE2E;

class Pair <T,V>
{

    // now we made the class more generic which can also supports for two distinct types
    T first;
    V second;

    public Pair (T first, V second )
    {
        this.first = first;
        this.second = second;
    }
}

public class MulitTypeGenericClass {
    public static void main(String[] args) {
        Pair<String,Integer > pair1  = new Pair<>("rahul", 21);
        System.out.println(pair1.first + " : "+pair1.second);
    }
    
}
