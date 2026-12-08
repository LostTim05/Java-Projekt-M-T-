
public abstract class Item
{
	protected String seltenheit;
	protected String name;
	
	public Item(String seltenheit, String name)
	{
		super();
		this.seltenheit = seltenheit;
		this.name = name;
	}

	public String getSeltenheit()
	{
		return seltenheit;
	}

	public void setSeltenheit(String seltenheit)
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
