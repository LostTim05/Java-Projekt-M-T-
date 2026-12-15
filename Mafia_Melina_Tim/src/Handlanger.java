import java.util.ArrayList;

public class Handlanger extends Figur
{
	private int seltenheit;

	public Handlanger(String name, String bild, int hp, int defense, int damage, int maxHp, int seltenheit)
	{
		super(name, bild, hp, defense, damage, maxHp);
		this.seltenheit = seltenheit;
	}

	public int getSeltenheit()
	{
		return seltenheit;
	}

	public void setSeltenheit(int seltenheit)
	{
		this.seltenheit = seltenheit;
	}
}
