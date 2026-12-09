import java.util.ArrayList;

public class Handlanger extends Figur
{
	private String seltenheit;

	public Handlanger(String name, int hp, int defense, int damage, int maxHp, ArrayList<Item> inventarList,
			String seltenheit)
	{
		super(name, hp, defense, damage, maxHp, inventarList);
		this.seltenheit = seltenheit;
	}

	public String getSeltenheit()
	{
		return seltenheit;
	}

	public void setSeltenheit(String seltenheit)
	{
		this.seltenheit = seltenheit;
	}
}
