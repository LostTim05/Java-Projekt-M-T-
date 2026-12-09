
public abstract class Handlanger
{
	private String name;
	private int hp;
	private int defense;
	private int damage;
	private int maxHp;
	private String seltenheit;
	private int inventar;
	
	public Handlanger(String name, int hp, int defense, int damage, int maxHp, String seltenheit, int inventar)
	{
		super();
		this.name = name;
		this.hp = hp;
		this.defense = defense;
		this.damage = damage;
		this.maxHp = maxHp;
		this.seltenheit = seltenheit;
		this.inventar = inventar;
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

	public int getMaxHp()
	{
		return maxHp;
	}

	public void setMaxHp(int maxHp)
	{
		this.maxHp = maxHp;
	}

	public String getSeltenheit()
	{
		return seltenheit;
	}

	public void setSeltenheit(String seltenheit)
	{
		this.seltenheit = seltenheit;
	}

	public int getInventar()
	{
		return inventar;
	}

	public void setInventar(int inventar)
	{
		this.inventar = inventar;
	}

	@Override
	public String toString()
	{
		return name;
	}
}
