import java.util.ArrayList;

public class Boss extends Figur
{
	private ArrayList<Item> itemList = new ArrayList();

	public Boss(String name, int hp, int defense, int damage, int maxHp, ArrayList<Item> inventarList,
			ArrayList<Item> itemList)
	{
		super(name, hp, defense, damage, maxHp, inventarList);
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
