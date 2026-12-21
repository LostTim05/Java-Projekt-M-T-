
public abstract class Item
{
	protected int seltenheit;
	protected String name;
	
	public Item(int seltenheit, String name)
	{
		super();
		this.seltenheit = seltenheit;
		this.name = name;
	}

	public int getSeltenheit()
	{
		return seltenheit;
	}

	public void setSeltenheit(int seltenheit)
	{
		this.seltenheit = seltenheit;
	}

	public String getName()
	{
		return name;
	}

	public void setName(String name)
	{
		this.name = name;
	}

	@Override
	public String toString()
	{
		return name + "\n" + seltenheit;
	}
}
