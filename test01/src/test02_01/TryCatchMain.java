package test02_01;

import java.util.Scanner;

public class TryCatchMain {

	public static void main(String[] args) {
		// 1.키보드로부터 입력받는다.
		Scanner scan = new Scanner(System.in);
		System.out.print("정수: ");
		String data = scan.nextLine();
		try {
			
			// 2. 입력받은 문자열을 정수로 형변환
			int number = Integer.parseInt(data);

			// 3. 숫자가 양수이면 양수, 0이면 0, 음수이면 음수
			if (number > 0) {
				System.out.printf("number : %d => %s \n", number, "양수");
			} else if(number == 0) {
				System.out.printf("number : %d => %s \n", number, "0");
			} else {
				System.out.printf("number : %d => %s \n", number, "음수");
			}
			
		} catch (NumberFormatException e) {
			System.out.printf("정수를 다시 입력하세요 \n");
		} catch (Exception e) {
			System.out.printf("죄송합니다. 예외 발생입니다.");
		}
		
		// 4. 종료
		scan.close();
		System.out.println("The end");

	}

}
