package week13;

public class Character {

	private String name;
	private int level;
	private int hp;
	private int maxHp;
	
	public Character(String name, int level, int hp, int maxHp)
	{
		this.name = name;
		this.level = level;
		this.hp = maxHp;
		this.maxHp = maxHp;
	}
	
	public void printlnfo()
	{
		System.out.println("이름: " + name);
		System.out.println("레벨: " + level);
		System.out.println("체력: " + hp);
		System.out.println("최대체력: " + maxHp);
	}
	
	public void takeDamage(int damage)
	{
		hp = hp - damage;
		System.out.println("(" + name + "이" + damage +"의" + "damage를 받았습니다!" + ")");
	}
	
	public void levelup()
	{
		level = level + 1;
		System.out.println("(" + name + "의 레벨이" + level + "로 올랐습니다." + ")");
	}

}
