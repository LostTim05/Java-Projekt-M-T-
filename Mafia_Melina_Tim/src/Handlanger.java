import java.util.ArrayList;

public class Handlanger extends Figur
{
	private String seltenheit;

	public Handlanger(String name, String bild, int hp, int defense, int damage, int maxHp, String seltenheit)
	{
		super(name, bild, hp, defense, damage, maxHp);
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
