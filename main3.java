class Superclass
{
    int number=56;
}
class Subclass extends Superclass
{
    int number=96;
    void printNumber(){
        System.out.println(number);
    }
}
class Main{
    public static void main(String args[]){
        subclass sub=new Subclass();
        sub.printNumber();
    }
}