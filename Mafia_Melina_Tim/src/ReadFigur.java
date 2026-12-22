import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

//import com.sun.tools.javac.util.Convert;

public class ReadFigur
{
	public void ReadHandlanger(ArrayList<Handlanger> HandlangerList)
	{
		try
		{
			String zeile = null;
			BufferedReader in = new BufferedReader(new FileReader("src\\Vorlagen\\Handlanger.txt"));
			
			try
			{
				zeile = in.readLine();
				while ((zeile = in.readLine()) != null)
				{
					Handlanger h = new Handlanger();
					String[] split = zeile.split(";");
					
					h.setSeltenheit(Integer.parseInt(split[0]));
					h.setName(split[1]);
					h.setBild(split[2]);
					h.setHp(Integer.parseInt(split[3]));
					h.setDefense(Integer.parseInt(split[4]));
					h.setDamage(Integer.parseInt(split[5]));
					h.setMaxHp(Integer.parseInt(split[6]));
					
					HandlangerList.add(h);
//					HandlangerList.add(new Handlanger(Integer.parseInt(split[0]), split[1], split[2], Integer.parseInt(split[3]), Integer.parseInt(split[4]), Integer.parseInt(split[5]), Integer.parseInt(split[6])));
					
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
	
	public void ReadBoss(ArrayList<Boss> BossList)
	{
		try
		{
			String zeile = null;
			BufferedReader in = new BufferedReader(new FileReader("src\\Vorlagen\\Boss.txt"));
			
			try
			{
				zeile = in.readLine();
				while ((zeile = in.readLine()) != null)
				{
					Boss b = new Boss();
					String[] split = zeile.split(";");
					
					b.setLevel(Integer.parseInt(split[0]));
					b.setTeam(split[1]);
					b.setName(split[2]);
					b.setBild(split[3]);
					b.setHp(Integer.parseInt(split[4]));
					b.setDefense(Integer.parseInt(split[5]));
					b.setDamage(Integer.parseInt(split[6]));
					b.setMaxHp(Integer.parseInt(split[7]));
					b.setItem(split[8]);
					
					BossList.add(b);
					//BossList.add(new Boss(Integer.parseInt(split[0]), split[1], split[2], split[3], Integer.parseInt(split[4]), Integer.parseInt(split[5]), Integer.parseInt(split[6]), Integer.parseInt(split[7]), split[8]));
					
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
