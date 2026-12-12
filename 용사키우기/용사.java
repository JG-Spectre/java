package 용사키우기;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Scanner;

public class 용사 {
	private String name;
	private int level;
	private int hp;
	private int maxhp;
	private int shield;
	private int startshield;
	private int attack;
	private int defense;
	private int intel;
	private int stage;
	private int coin;
	private final List<아이템> inventory = new ArrayList<>();

	public 용사(String name, int maxHp, int shield, int attack, int defense, int intel) {
		this.name = name;
		this.level = 1;
		this.maxhp = maxHp;
		this.hp = maxHp;
		this.shield = shield;
		this.attack = attack;
		this.defense = defense;
		this.intel = intel;
	}

	public void 아이템추가(아이템 item) {
		inventory.add(item);
	}

	public void 아이템사용(아이템 item) {

	}

	public void 데미지받기(int damage) throws 게임오버Exception {
		hp -= damage;
	}

	public void 상태출력() {
		System.out.printf("[%s] Lv.%d HP:%d/%d SHIELD:%d ATK:%d DEF:%d INT:%d %dG%n", name, level, hp, maxhp, startshield, attack,
				defense,intel,coin);
	}

	public String 이름반환() {
		return name;
	}

	public int 체력반환() {
		return hp;
	}

	public void 체력설정(int hp) {
		this.hp = hp;
		if (this.hp > this.maxhp)
			this.hp = this.maxhp;
	}

	public void 체력추가(int addhp) {
		this.hp += addhp;
		if (this.hp > this.maxhp)
			this.hp = this.maxhp;
	}

	public int 단계반환() {
		return stage;
	}

	public int 코인반환() {
		return coin;
	}

	public List<아이템> 인벤토리반환() {
		return inventory;
	}

	public void 토벌() {
		Scanner sc = new Scanner(System.in);
		System.out.println();
		switch (단계반환()) {
		case 1:
			System.out.println("무엇이든 천천히 하는 것이 중요하다.");
			break;
		case 2:
			System.out.println("평범한 숲처럼 보이지만, 위험요소가 득실거린다.");
			break;
		case 3:
			System.out.println("녀석들을 캐물으면 무언가 단서가 나오지 않을까?");
			break;
		case 4:
			System.out.println("여기에 통로가 있다고 하던데.");
			break;
		case 5:
			System.out.println("이곳 어딘가에 녀석에게로 향하는 곳이 있을것이다.");
			break;
		case 6:
			System.out.println("녀석의 기운에 구역질이 올라오는군.");
			break;
		case 7:
			System.out.println("마지막이다.");
			break;
		}
		System.out.print("토벌을 시작할까? (현재 토벌 지역 : ");
		switch (단계반환()) {
		case 1:
			System.out.print("고블린 동굴");
			break;
		case 2:
			System.out.print("울창한 숲");
			break;
		case 3:
			System.out.print("산적 전초기지");
			break;
		case 4:
			System.out.print("파괴된 도시");
			break;
		case 5:
			System.out.print("마법이 깃든 숲");
			break;
		case 6:
			System.out.print("마계 초원");
			break;
		case 7:
			System.out.print("마왕성");
			break;
		}
		System.out.print(")\n1. 가자!\n2. 이전 지역 소탕 (이전 소탕 지역 : ");
		switch (단계반환()) {
		case 1:
			System.out.print("없음");
			break;
		case 2:
			System.out.print("고블린 동굴");
			break;
		case 3:
			System.out.print("울창한 숲");
			break;
		case 4:
			System.out.print("산적 전초기지");
			break;
		case 5:
			System.out.print("파괴된 도시");
			break;
		case 6:
			System.out.print("마법이 깃든 숲");
			break;
		case 7:
			System.out.print("마계 초원");
			break;
		}
		System.out.print(")\n3. 뒤로\n>>");
		int choice = sc.nextInt();
		switch (choice) {
		case 1: {
			switch (단계반환()) {
			case 1:
				토벌_고블린동굴(true);
				break;
			case 2:
				토벌_울창한숲(true);
				break;
			case 3:
				토벌_산적전초기지(true);
				break;
			case 4:
				토벌_파괴된도시(true);
				break;
			case 5:
				토벌_마법이깃든숲(true);
				break;
			case 6:
				토벌_마계초원(true);
				break;
			case 7:
				토벌_마왕성();
				break;
			}
		}
		case 2: {
			switch (단계반환()) {
			case 1:
				System.out.println("이전 단계? 내가 뭐, 이 마을이라도 토벌해야되나?");
				break;
			case 2:
				토벌_고블린동굴(false);
				break;
			case 3:
				토벌_울창한숲(false);
				break;
			case 4:
				토벌_산적전초기지(false);
				break;
			case 5:
				토벌_파괴된도시(false);
				break;
			case 6:
				토벌_마법이깃든숲(false);
				break;
			case 7:
				토벌_마계초원(false);
				break;
			}
		}
		}
	}

	private void 토벌_고블린동굴(boolean isNew) {

	}

	private void 토벌_울창한숲(boolean isNew) {

	}

	private void 토벌_산적전초기지(boolean isNew) {

	}

	private void 토벌_파괴된도시(boolean isNew) {

	}

	private void 토벌_마법이깃든숲(boolean isNew) {

	}

	private void 토벌_마계초원(boolean isNew) {

	}

	private void 토벌_마왕성() {

	}

	public void 상점() {
		HashMap<String, 아이템> shopitems = new LinkedHashMap<String, 아이템>();
		shopitems.put(아이템아이디.WOODEN_SWORD.toString(), new 장비아이템(아이템아이디.WOODEN_SWORD, 3, 0, 장비타입.무기, 400));
		shopitems.put(아이템아이디.IRON_SWORD.toString(), new 장비아이템(아이템아이디.IRON_SWORD, 9, 0, 장비타입.무기, 1000));
		shopitems.put(아이템아이디.IRON_SHIELD.toString(), new 장비아이템(아이템아이디.IRON_SHIELD, 5, 3, 장비타입.무기, 1200));
		shopitems.put(아이템아이디.IRON_SPEAR.toString(), new 장비아이템(아이템아이디.IRON_SPEAR, 7, 0, 장비타입.무기,1500));

		shopitems.put(아이템아이디.LEATHER_ARMOR.toString(), new 장비아이템(아이템아이디.LEATHER_ARMOR, 3, 0, 장비타입.방어구,600));
		shopitems.put(아이템아이디.IRON_PLATE.toString(), new 장비아이템(아이템아이디.IRON_PLATE, 3, 0, 장비타입.방어구,1400));
		shopitems.put(아이템아이디.IRON_ARMOR.toString(), new 장비아이템(아이템아이디.IRON_ARMOR, 3, 0, 장비타입.방어구,2000));
		shopitems.put(아이템아이디.STEEL_PLATE.toString(), new 장비아이템(아이템아이디.STEEL_PLATE, 3, 0, 장비타입.방어구,3500));

		shopitems.put(아이템아이디.SMALL_HEALTH_POTION.toString(), new 소모품아이템(아이템아이디.SMALL_HEALTH_POTION, 30, 60));
		shopitems.put(아이템아이디.HEALTH_POTION.toString(), new 소모품아이템(아이템아이디.HEALTH_POTION, 80, 200));
		shopitems.put(아이템아이디.BIG_HEALTH_POTION.toString(), new 소모품아이템(아이템아이디.BIG_HEALTH_POTION, 200, 1000));
		shopitems.put(아이템아이디.HUGE_HEALTH_POTION.toString(), new 소모품아이템(아이템아이디.HUGE_HEALTH_POTION, 9999, 5000));

		System.out.println("\n이 마을 상점이다. 어떤걸 구매해볼까? ( 잔액 : " + 코인반환() + "코인 )");
		this.coin += 20000;
		아이템아이디 목록;
		Scanner sc = new Scanner(System.in);
		while (true) {
			for (Object s : shopitems.keySet())
			{
				
				System.out.println(shopitems.get(s));
			}
			
			System.out.println("[나가기] 상점 나가기");
			String buying = sc.nextLine();
			if (buying.matches("나가기"))
				break;
			if (!shopitems.containsKey(buying)) {
				System.out.println("이런 건 팔지 않아.\n");
				continue;
			}
			아이템 item = shopitems.get(buying);
			if (this.coin >= item.value) {
				System.out.println(
						item.이름반환() + " 아이템을 " + item.value + "코인에 살까?(y/n) ( 내 잔액 : " + this.coin + "코인 )");
				while (true) {
					String confirm = sc.nextLine();
					if (confirm.matches("y")) {
						아이템추가(item);
						this.coin -= item.value;
						System.out.println(item.이름반환() + " 아이템을 구매했다.\n");
						break;
					} else if (confirm.matches("n")) {
						System.out.println("역시 아닌것 같아.\n");
						break;
					} else
						System.out.println("좀만 더 고민을 해봐야겠어.\n");
				}
			} else
				System.out.println("돈이 없어. ( 내 잔액 : " + this.coin + "코인, 상품 가격 : " + item.value + "코인 )\n");
		}

//		목록.표시이름반환();
	}

	public void 단련() {
		Scanner sc = new Scanner(System.in);
		while (true) {
			System.out.print("\n이 마을 단련장이다. 어떤걸 단련해볼까? (잔액 : " + 코인반환()
					+ "코인, 모든 단련은 100코인을 소모한다.)\n1. 체력 단련\n2. 공격력 단련\n3. 방어력 단련\n4. 공부\n5. 뒤로\n>>");
			int choice = sc.nextInt();
			switch (choice) {
			case 1: {
				if (코인반환() >= 100) {
					if (hp == maxhp)
						hp += 5;
					maxhp += 5;
					coin -= 100;
					System.out.println("체력 단련 완료\n최대체력이 5 증가했다.\n");
				} else
					System.out.println("단련하기엔 잔액이 부족하다.");
				break;
			}
			case 2: {
				if (코인반환() >= 100) {
					attack += 1;
					coin -= 100;
					System.out.println("공격력 단련 완료\n공격력이 1 증가했다.\n");
				} else
					System.out.println("단련하기엔 잔액이 부족하다.");
				break;
			}
			case 3: {
				if (코인반환() >= 100) {
					defense += 1;
					coin -= 100;
					System.out.println("방어력 단련 완료\n방어력이 1 증가했다.\n");
				} else
					System.out.println("단련하기엔 잔액이 부족하다.");
				break;
			}
			case 4: {
				if (코인반환() >= 100) {
					intel += 1;
					coin -= 100;
					System.out.println("지식 공부 완료\n지능이 1 증가했다.\n");
				} else
					System.out.println("단련하기엔 잔액이 부족하다.");
				break;
			}
			case 5: {
				System.out.println("단련장을 나왔다.");
				return;
			}
			}
		}
	}

	public void 인벤토리() {
		System.out.println("내가 뭘 가지고 있지?");
		System.out.println(인벤토리반환());
		// 아이템 사용 및 착용 여부

	}

	public void 프로필() {
		System.out.println("\n이게 나다.");
		상태출력();
	}
	
	public boolean 포기() {
		Scanner sc = new Scanner(System.in);
		System.out.println("세계에 파멸을 불러올 자의 용서하시겠습니까? ( 포기하려면 \"포기\" 입력 )");
		String surrender = sc.nextLine();
		if (surrender.matches("포기")) return true;
		System.out.println("그래. 이런 녀석을 왜 용서해야되는거지?");
		return false;
	}

	public int getLevel() {
		return level;
	}

	public void setLevel(int level) {
		this.level = level;
	}

	public int getMaxhp() {
		return maxhp;
	}

	public void setMaxhp(int maxhp) {
		this.maxhp = maxhp;
	}

	public int getShield() {
		return shield;
	}

	public void setShield(int shield) {
		this.shield = shield;
	}

	public int getMaxshield() {
		return startshield;
	}

	public void setMaxshield(int maxshield) {
		this.startshield = maxshield;
	}

	public int getAttack() {
		return attack;
	}

	public void setAttack(int attack) {
		this.attack = attack;
	}

	public int getDefense() {
		return defense;
	}

	public void setDefense(int defense) {
		this.defense = defense;
	}

}
