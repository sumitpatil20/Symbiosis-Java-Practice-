//98.How to create Multidimensional array program in java
public class Prog76{
	public static void main(String[] args){
		int [][]a ; 
		a =new int[2][3];
		a[0][0]=10;
		a[0][1]=20;
		a[0][2]=70;
		
		a[1][0]=30;
		a[1][1]=40;
		a[1][2]=50;
		
		System.out.println(a);
		for(int i = 0; i< 2;i++){
		   for(int j=0; j<3; j++){
			   System.out.println(a[i][j]);
		   }
		}
		
		String [][]s = {{"Sumit","Tanmay"},{"Rahul","Priyant"}};
		for(int i = 0; i< 2;i++){
		   for(int j=0; j<2; j++){
			   System.out.println(s[i][j]);
		   }
		}

		
	}
}