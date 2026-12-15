import java.util.ArrayList;

public class Boss extends Figur
{
	private int level;
	private ArrayList<Item> itemList = new ArrayList();

	public Boss(int level, String name, String bild, int hp, int defense, int damage, int maxHp, ArrayList<Item> inventarList)
	{
		this.level = level;
		super(name, bild, hp, defense, damage, maxHp);
		this.itemList = itemList;
	}

	public ArrayList<Item> getItemList()
	{
		return itemList;
	}

	public void setItemList(ArrayList<Item> itemList)
	{
		this.itemList = itemList;
	}
}
