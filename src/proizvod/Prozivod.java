package proizvod;
import java.util.Scanner;
public class Prozivod {

	public static void main(String[] args) {
		Scanner input=new Scanner(System.in);
		System.out.println("Presmetaj go i ispecati go proizvodot na clenovite vo nizata");
		System.out.println("Vcitaj broj na clenovi vo niza");
		int n=input.nextInt();
		int niza[]=new int[n];
		System.out.println("Vcitaj clenovi vo niza");
		for(int i=0;i<niza.length;i++) {
			System.out.println(i+"-->");
			niza[i]=input.nextInt(); //Vcitaj niza[i]- i-ti clen na nizata
			
		}
		double p=1;
		for(int i=0;i<niza.length;i++) {
			p=p*niza[i];
		}
		System.out.println("p="+p);

	}

}
