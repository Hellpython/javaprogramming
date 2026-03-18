package week13;

public class Main {

	public static void main(String[] args) {
		
		Character[] character = new Character[4];
		
		character[0] = new Character("초보자", 10, 100, 100);
		character[1] = new Warrior("기사단장", 10, 500, 500, 150, 80);
		character[2] = new Warrior("검사", 100, 100, 100, 50, 50);
		character[3] = new Mage("마법사", 100, 100, 100, 200, 300, 300);
		
		System.out.println("=========== 전제 캐릭터 정보 ==========");
		character[0].printlnfo();
		System.out.println("----------------------------------");
		character[1].printlnfo();
		System.out.println("----------------------------------");
		character[2].printlnfo();
		System.out.println("----------------------------------");
		character[3].printlnfo();
		
		System.out.println("=== 캐릭터 액션 ===");
		character[0].levelup();
		character[1].takeDamage(100);
		
		System.out.println("===직업별 특수 기술===");
		if (character[1] instanceof Warrior)
		{
			((Warrior)character[1]).powerAttack();
		}
		
		if (character[2] instanceof Warrior)
		{
			((Warrior)character[2]).powerAttack();
		}
		
		if (character[3] instanceof Mage)
		{
			((Mage)character[3]).castSpell(50);
		}
		
	}

}
