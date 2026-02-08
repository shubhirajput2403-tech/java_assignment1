import java.util.Scanner;
public class Assignment1{
	public static void main(String[] args){
		Scanner sc=new Scanner(System.in);
		System.out.print("Type of building:- Domestic / Commercial ");
		String B= sc.next();
		B=B.toUpperCase();
		System.out.print("Amount insured : ");
		double A=sc.nextDouble();
		System.out.print("Number of previous claims : ");
		int C=sc.nextInt();
	
		if(B.equals("DOMESTIC")){
			if(C==0){
				if(A>=100000.0){
					double a=(.25*A)/100 +50.0;
					double p=a- a*.1;
					System.out.print("Premium amount: %.2f", p);

				}
				else{
					double a=(.3*A)/100.0+50;
					double p=a-(a*.1);
					System.out.print("Premium amount: %.2f", p);
				}
			}
			else{
				if(A>=100000.0){
					double p= (.25*A)/100.0 +50.0;
					System.out.print("Premium amount: %.2f", p);
				}
				else{
					double p=(.30*A)/100.0+50.0;
					System.out.print("Premium amount: %.2f", p);
				}
			}

		}
		else if(B.equals("COMMERCIAL")){
			if(C==0){
				if(A>=250000.0){
					double a=(.75*A)/100.0+80.0;
					double p= a-(a*.15);
					System.out.print("Premium amount: %.2f", p);
				}
				else{
					double a=(.50*A)/100.0+80.0;
					double p=a-(a*.15);
					System.out.print("Premium amount: %.2f", p);
				}
			}
			else{
				if(A>=250000.0){
					double p= (.75*A)/100.0+80.0;
					System.out.print("Premium amount: %.2f", p);
				}
				else{
					double p= (.5*A)/100.0+80.0;
					System.out.print("Premium amount: %.2f", p);
				}
			}

		}
		else{
			System.out.print("Sorry we are not able to find");
		}
	}
}