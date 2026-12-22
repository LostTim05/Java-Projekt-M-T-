import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

public class ReadItem
{
	private ArrayList<Waffe> WaffenList = new ArrayList<Waffe>();
	private ArrayList<Armor> ArmorList = new ArrayList<Armor>();
	private ArrayList<Extras> ExtrasList = new ArrayList<Extras>();
	
	public void ReadWaffe()
	{
		try
		{
			String zeile = null;
			BufferedReader in = new BufferedReader(new FileReader("src\\Vorlagen\\Waffen.txt"));
			
			try
			{
				zeile = in.readLine();
				while ((zeile = in.readLine()) != null)
				{
					String[] split = zeile.split(";");
					WaffenList.add(new Waffe(Integer.parseInt(split[0]), split[1], Integer.parseInt(split[2])));
					
					System.out.println(zeile);
				}
			}
			catch (IOException ex)
			{
				System.out.println(ex.getMessage());
			}
			finally
			{
				in.close();
			}
		}
		catch (IOException e)
		{
			System.out.println("Fehler beim Einlesen des Items");
		}
	}
	
	public void ReadArmor()
	{
		try
		{
			String zeile = null;
			BufferedReader in = new BufferedReader(new FileReader("src\\Vorlagen\\Armor.txt"));
			
			try
			{
				zeile = in.readLine();
				while ((zeile = in.readLine()) != null)
				{
					String[] split = zeile.split(";");
					ArmorList.add(new Armor(Integer.parseInt(split[0]), split[1], Integer.parseInt(split[2])));
					
					System.out.println(zeile);
				}
			}
			catch (IOException ex)
			{
				System.out.println(ex.getMessage());
			}
			finally
			{
				in.close();
			}
		}
		catch (IOException e)
		{
			System.out.println("Fehler beim Einlesen des Items");
		}
	}
	
	public void ReadExtras()
	{
		try
		{
			String zeile = null;
			BufferedReader in = new BufferedReader(new FileReader("src\\Vorlagen\\Extras.txt"));
			
			try
			{
				zeile = in.readLine();
				while ((zeile = in.readLine()) != null)
				{
					String[] split = zeile.split(";");
					ExtrasList.add(new Extras(Integer.parseInt(split[0]), split[1]));
					
					System.out.println(zeile);
				}
			}
			catch (IOException ex)
			{
				System.out.println(ex.getMessage());
			}
			finally
			{
				in.close();
			}
		}
		catch (IOException e)
		{
			System.out.println("Fehler beim Einlesen des Items");
		}
	}
}
