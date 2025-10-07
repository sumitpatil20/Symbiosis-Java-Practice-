//54.How to SQL Date in java Program 
import java.sql.Date;
public class Prog61{
public static void main(String[] args) {
String str="2015-03-31";
Date date=Date.valueOf(str);//converting string into sql date
System.out.println(date);
}
}

