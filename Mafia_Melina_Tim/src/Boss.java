import java.util.ArrayList;

public class Boss extends Figur
{
	private ArrayList<Item> itemList = new ArrayList();

	public Boss(String name, String bild, int hp, int defense, int damage, int maxHp, ArrayList<Item> inventarList)
	{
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
