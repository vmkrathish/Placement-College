
class DefaultConstruct{ {
    int a;
    byte b;
    short sh;
    long l;
    float f;
    double d;
    boolean bo;
    char ch;
    String st;
        
    public void print(){
            System.out.println(a + "\n" + b + "\n" + sh + "\n" + l + "\n" + f + "\n" + d + "\n" + bo + "\n" + ch + "\n" + st);
    }
    
    public static void main(String[] args) {
        DefaultConstruct m = new DefaultConstruct();
        m.print();
    }
}
