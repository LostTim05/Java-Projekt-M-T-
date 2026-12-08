
public class Boss
{
	private String name;
	private int hp;
	private int defense;
	private int damage;
	private int lootpot;
	
	public Boss(String name, int hp, int defense, int damage, int lootpot)
	{
		super();
		this.name = name;
		this.hp = hp;
		this.defense = defense;
		this.damage = damage;
		this.lootpot = lootpot;
	}

	public String getName()
	{
		return name;
	}

	public void setName(String name)
	{
		this.name = name;
	}

	public int getHp()
	{
		return hp;
	}

	public void setHp(int hp)
	{
		this.hp = hp;
	}

	public int getDefense()
	{
		return defense;
	}

	public void setDefense(int defense)
	{
		this.defense = defense;
	}

	public int getDamage()
	{
		return damage;
	}

	public void setDamage(int damage)
	{
		this.damage = damage;
	}

	public int getLootpot()
	{
		return lootpot;
	}

	public void setLootpot(int lootpot)
	{
		this.lootpot = lootpot;
	}

	@Override
	public String toString()
	{
		return name;
	}
}
