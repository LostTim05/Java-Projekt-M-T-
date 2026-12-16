import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

public class ReadFigur
{
	private ArrayList<Handlanger> HandlangerList = new ArrayList<Handlanger>();
	private ArrayList<Boss> BossList = new ArrayList<Boss>();
	
	public void ReadHandlanger()
	{
		try
		{
			String zeile = null;
			BufferedReader in = new BufferedReader(new FileReader("H:\\11. Klasse\\Java\\Projekt\\Handlanger.txt"));
			
			try
			{
				zeile = in.readLine();
				while ((zeile = in.readLine()) != null)
				{
					String[] split = zeile.split(";");
					HandlangerList.add(new Handlanger(Integer.parseInt(split[0]), split[1], split[2], Integer.parseInt(split[3]), Integer.parseInt(split[4]), Integer.parseInt(split[5]), Integer.parseInt(split[6])));
					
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
			System.out.println("Fehler beim Einlesen der Handlanger");
		}
	}
	
	public void ReadBoss()
	{
		try
		{
			String zeile = null;
			BufferedReader in = new BufferedReader(new FileReader("H:\\11. Klasse\\Java\\Projekt\\Boss.txt"));
			
			try
			{
				zeile = in.readLine();
				while ((zeile = in.readLine()) != null)
				{
					String[] split = zeile.split(";");
					BossList.add(new Boss(Integer.parseInt(split[0]), split[1], split[2], split[3], Integer.parseInt(split[4]), Integer.parseInt(split[5]), Integer.parseInt(split[6]), Integer.parseInt(split[7]), split[8]));
					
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
			System.out.println("Fehler beim Einlesen der Handlanger");
		}
	}
}
