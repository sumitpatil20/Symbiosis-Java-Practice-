//40.How to remove space in string both end in java Program
public class Prog53{
public static void main(String [] args){
String s = "   Hello  World   ";
System.out.println(s);
String s1 = s.trim();
System.out.println(s1);

String a = "    Sumit  Patil   ";
System.out.println(a);
String b = a.strip();
System.out.println(b);
}
}