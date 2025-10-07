//48.How to create constructor overloading in java Program
class Const{
public Const(int x){
this(10,20);
System.out.println("One Parameterised Constructor");
}
public Const(int a , int b){
System.out.println("Two Parameterised Constructor");
}
public Const(){
this(10);
System.out.println("Default Constructor");
}
}
public class Prog56{
public static void main(String[] args){
Const cs = new Const();

}
}
