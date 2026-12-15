import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

import javax.swing.JOptionPane;

public class Controller
{
	private Login login;
	
	private BufferedReader in;
	private BufferedWriter out;
	
	public Controller()
	{
		this.login = new Login(this);
	}
	
	public void LoginVersuch(String benutzername, String passwort)
	{
		
		if(benutzername.length() < 3)
		{
			login.getLblFehlermeldung().setText("Benutzername muss mindestens 3 Buchstaben haben!");
		}
		else
		{
			try
			{
				in = new BufferedReader(new FileReader("Benutzerdaten\\" + benutzername + "\\anmeldedaten.txt"));
				
				try
				{
					String zeile = null;
					
					try
					{
						while((zeile = in.readLine()) != null)
						{
							String[] anmeldeDaten = zeile.split(";");
							
							if(anmeldeDaten[0].equals(benutzername) == true && anmeldeDaten[1].equals(passwort) == true)
							{
								JOptionPane.showMessageDialog(null, "Erfolgreich eingeloggt!");
							}
							else if(anmeldeDaten[0].equals(benutzername) == true && anmeldeDaten[1].equals(passwort) == false)
							{
								login.getLblFehlermeldung().setText("Passwort ist falsch!");	
							}
						}
					}
					catch(IOException e)
					{
						e.printStackTrace();
					}
					finally
					{
						in.close();
					}
				}
				catch(IOException e)
				{
					e.printStackTrace();
				}
			}
			catch(FileNotFoundException e)
			{
				login.getLblFehlermeldung().setText("Benutzerkonto ist nicht vorhanden!");
				
				if(JOptionPane.showConfirmDialog(null, "Benutzerkonto ist nicht vorhanden! Wollen Sie ein neues Konto erstellen?") == 0)
				{
					NeuerAccount(benutzername, passwort);
				}
			}
		}
	}
	
	public void NeuerAccount(String benutzername, String passwort)
	{
		try
		{	
			File einzelnerOrdner = new File("Benutzerdaten/" + benutzername);
			
			
			out = new BufferedWriter(new FileWriter("Benutzerdaten\\" + benutzername + "\\anmeldedaten.txt"));
			
			String zeile = null;
				
			try
			{
				out.write(benutzername + ";" + passwort);
			}
			catch(IOException e)
			{
				e.printStackTrace();
			}
			finally
			{
				try
				{
					out.close();
					JOptionPane.showMessageDialog(null, "Account erfolgreich erstellt!");
				}
				catch(IOException e)
				{
					e.printStackTrace();
				}
			}
		}
		catch(IOException e)
		{
			e.printStackTrace();
		}
	}
}