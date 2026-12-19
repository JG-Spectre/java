package 용사키우기;

import java.util.Scanner;

public class 용사키우기 {
	public static void main(String[] args) {
		용사키우기 starter = new 용사키우기();
		starter.start();
		System.out.println("\n푸딩은 그냥 다시 사오면 된다. 그냥 집에서 쉬자.");
	}
	void start()
	{
		Scanner sc = new Scanner(System.in);
		String heroname;
		System.out.println("용사의 이름은?");
		heroname = sc.nextLine();
		int sethp = 100;
		int setdef = 0;
		int setatk = 8;
		int setshd = 0;
		int setint = 4;
		while (true)
		{
			String heropos = null;
			System.out.println("용사의 가능성은?\n( 포용, 용맹, 인내, 대비, 지식 )");
			heropos = sc.nextLine();
			switch(heropos)
			{
				case "포용":{
					sethp += 30;
					setdef += 2;
					break;
				}
				case "용맹":{
					setatk += 4;
					break;
				}
				case "인내":{
					setdef += 8;
					setshd += 1;
					break;
				}
				case "대비":{
					setshd += 20;
					setdef += 1;
					break;
				}
				case "지식":{
					setatk += 2;
					setint += 16;
					break;
				}
				default:{
					continue;
				}
			}
			break;
		}
		용사 hero = new 용사(heroname,sethp,setshd,setatk,setdef,setint);
//		try
//		{
			introduction(hero.이름반환());
			hero.상태출력();
			
			while (true) {
				System.out.println();
				System.out.print("이제 뭘 해야될까?\n1. 토벌\n2. 상점\n3. 단련\n4. 인벤토리\n5. 프로필\n6. 포기\n>>");
				sc.nextLine();
				int main_choice = sc.nextInt();
				switch(main_choice) {
					case 1:hero.토벌();break;
					case 2:hero.상점();break;
					case 3:hero.단련();break;
					case 4:hero.인벤토리();break;
					case 5:hero.프로필();break;
					case 6:boolean surren = hero.포기();
					if (surren) return;
					System.out.println("내 푸딩을 훔쳐먹은 녀석은 이 마을에 큰 위협이 될거야.");
					break;
				}
			}
		
			
//		}
//		catch(게임오버Exception e)
//		{
//			System.out.println("게임 오버");
//			System.out.println(e.getMessage());
//		}
//		finally
//		{
//			sc.close();
//		}
	}
	void introduction(String heroname)
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("\n때는 마계가 지구와 공존하던 시절.");
		System.out.println("이 마을의 용사 "+heroname+".");
		System.out.println("\n넘어가려면 아무거나 입력하고 엔터");
		sc.next();
		System.out.println("\n배가 고파서 전에 사둔 푸딩을 먹으려 하는데...");
		System.out.println("아니글쎄 푸딩이 사라진 것이다!");
		System.out.println("\n넘어가려면 아무거나 입력하고 엔터");
		sc.next();
		System.out.println("\n그리고 놓여있는 쪽지 한장.");
		System.out.println("\n넘어가려면 아무거나 입력하고 엔터");
		sc.next();
		System.out.println("\n\"잘 먹고감 ㅋ -마왕\"");
		System.out.println("\n넘어가려면 아무거나 입력하고 엔터");
		sc.next();
		System.out.println("\n그렇게 용사는 모험을 시작하게 된다...");
		System.out.println("\n넘어가려면 아무거나 입력하고 엔터");
		sc.next();
		System.out.println();
	}
}
