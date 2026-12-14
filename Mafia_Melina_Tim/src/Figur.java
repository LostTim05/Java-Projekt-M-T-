import java.util.ArrayList;

public abstract class Figur
{
	protected String name;
	protected String bild;
	protected int hp;
	protected int defense;
	protected int damage;
	protected int maxHp;
	protected ArrayList<Item> inventarList = new ArrayList();

	public Figur(String name, String bild, int hp, int defense, int damage, int maxHp)
	{
		super();
		this.name = name;
		this.bild = bild;
		this.hp = hp;
		this.defense = defense;
		this.damage = damage;
		this.maxHp = maxHp;
		this.inventarList = inventarList;
	}

	public String getName()
	{
		return name;
	}

	public void setName(String name)
	{
		this.name = name;
	}
	
	public String getBild()
	{
		return bild;
	}

	public void setBild(String bild)
	{
		this.bild = bild;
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

	public ArrayList<Item> getInventarList()
	{
		return inventarList;
	}

	public void setInventarList(ArrayList<Item> inventarList)
	{
		this.inventarList = inventarList;
	}

	@Override
	public String toString()
	{
		return name;
	}
}
