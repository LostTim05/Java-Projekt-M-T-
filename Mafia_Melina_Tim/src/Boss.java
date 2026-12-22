import java.util.ArrayList;

public class Boss extends Figur
{
	private int level;
	private String team;
	private String item;
	
	public Boss()
	{
		
	}

	public Boss(int level, String team, String name, String bild, int hp, int defense, int damage, int maxHp, String item)
	{
		this.level = level;
		this.team = team;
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

	public String getTeam()
	{
		return team;
	}

	public void setTeam(String team)
	{
		this.team = team;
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
