
public class Armor extends Item
{
	private int defense;

	public Armor(String seltenheit, String name, int defense)
	{
		super(seltenheit, name);
		this.defense = defense;
	}

	public int getDefense()
	{
		return defense;
	}

	public void setDefense(int defense)
	{
		this.defense = defense;
	}
}
