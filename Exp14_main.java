package java2_14;

import java.util.Scanner;

public class Exp14_main {

	public static void main(String[] args) {
		Exp14_word wor = new Exp14_word();
		
		Scanner sc = new Scanner(System.in);
		
		
		wor.println();
		int num = sc.nextInt();
		
		System.out.println("計算したい数値を2回入力してください");
		int num2 = sc.nextInt();
		System.out.println("1回目 : "+num2);
		System.out.println("");
		int num3 = sc.nextInt();
		System.out.println("2回目 : "+num3);
		System.out.println("");
		
		switch(num) {
		
			case 1:
			System.out.println("計算結果 : "+ (num2 + num3));
			break;

			case 2:
			System.out.println("計算結果 : "+ (num2 - num3));	
			break;
			
			case 3:
				System.out.println("計算結果 : "+ (num2 * num3));
			break;
			
			case 4:
				System.out.println("計算結果 : "+ (num2 / num3));
			break;
		
			default:
				
		
		}
		System.out.println("処理を終了します");

	}

}
