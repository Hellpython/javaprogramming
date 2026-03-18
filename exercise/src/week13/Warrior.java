package week13;

public class Warrior extends Character {

	private int attack;
	private int defense;
	
	public Warrior(String name, int level, int hp, int maxHp,
					int attack, int defense) 
	{
		super(name, level, hp, maxHp);
		this.attack = attack;
		this.defense = defense;
	}
	
	@Override
	public void printlnfo()
	{
		super.printlnfo();
		System.out.println("공격력: " + attack);
		System.out.println("방어력: " + defense);
	}
	
	public void powerAttack()
	{
		System.out.println("(" + "강력한 공격!" + "공격력: " + attack * 2 + ")");
	}
	
}
