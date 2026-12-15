import java.util.ArrayList;

public class Boss extends Figur
{
	private int level;
	private String item;

	public Boss(int level, String name, String bild, int hp, int defense, int damage, int maxHp, String item)
	{
		this.level = level;
		super(name, bild, hp, defense, damage, maxHp);
		this.item = item;
	}

	public int getLevel()
	{
		return level;
	}

	public void setLevel(int level)
	{
		this.level = level;
	}

	public String getItem()
	{
		return item;
	}

	public void setItem(String item)
	{
		this.item = item;
	}
}
