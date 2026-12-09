
public class Boss extends Handlanger
{
	private int lootpot;

	public Boss(String name, int hp, int defense, int damage, int maxHp, String seltenheit, int inventar, int lootpot)
	{
		super(name, hp, defense, damage, maxHp, seltenheit, inventar);
		this.lootpot = lootpot;
	}

	public int getLootpot()
	{
		return lootpot;
	}

	public void setLootpot(int lootpot)
	{
		this.lootpot = lootpot;
	}
}
