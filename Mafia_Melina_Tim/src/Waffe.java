
public class Waffe extends Item
{
	private int damage;

	public Waffe(String seltenheit, String name, int damage)
	{
		super(seltenheit, name);
		this.damage = damage;
	}

	public int getDamage()
	{
		return damage;
	}

	public void setDamage(int damage)
	{
		this.damage = damage;
	}
}
