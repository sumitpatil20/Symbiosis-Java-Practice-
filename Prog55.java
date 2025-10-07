//43.Find Length, Concatenate and Replace String in Java Program
public class Prog55{
public static void main(String[] args){
String s = "Sumit";
System.out.println(s.length());
String s1 = "Patil";
String s2 = s.concat(s1);
System.out.println(s2);
String s3 = s.replaceAll(s,"Tanmay");
System.out.println(s3);
}
}