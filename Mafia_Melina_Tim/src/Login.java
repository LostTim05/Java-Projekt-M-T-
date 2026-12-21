import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.Base64;

import javax.swing.JOptionPane;

public class Login
{
	private LoginGUI loginGUI;
	
	private BufferedReader in;
	private BufferedWriter out;
	
	private SecureRandom random;
	
//	private byte[] salt;
	private byte[] verschlüsseltesPasswort;
	
	private MessageDigest md;
	
	public Login()
	{
		this.loginGUI = new LoginGUI(this);
		
<<<<<<< HEAD
=======
		salt = new byte[16];
>>>>>>> branch 'main' of https://github.com/LostTim05/Java-Projekt-M-T-.git
		verschlüsseltesPasswort = new byte[16];
				
		try 
		{
			md = MessageDigest.getInstance("SHA-512");
		}
		catch (NoSuchAlgorithmException e) 
		{
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		//salt = new byte[16];
		//random = new SecureRandom();
		//random.nextBytes(salt);
		//md.update(salt);
	}
	
	public void LoginVersuch(String benutzername, String passwort)
	{
		if(benutzername.length() < 3)
		{
			loginGUI.getLblFehlermeldung().setText("Benutzername muss mindestens 3 Buchstaben haben!");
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
							
							anmeldeDaten[1] = anmeldeDaten[1].trim();
							
							byte[] stored = Base64.getDecoder().decode(anmeldeDaten[1]);
							
							verschlüsseltesPasswort = md.digest(passwort.getBytes(StandardCharsets.UTF_8));
							
							if(anmeldeDaten[0].equals(benutzername) == true && MessageDigest.isEqual(verschlüsseltesPasswort, stored) == true)
							{
								JOptionPane.showMessageDialog(null, "Erfolgreich eingeloggt!");
								new Controller();
							}
							else if(anmeldeDaten[0].equals(benutzername) == true && MessageDigest.isEqual(verschlüsseltesPasswort, stored) == false)
							{
								loginGUI.getLblFehlermeldung().setText("Passwort ist falsch!");	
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
//			File einzelnerOrdner = new File("Benutzerdaten");
//			
//			if(einzelnerOrdner.mkdir() == true)
//			{
//				System.out.println("Ordner wurde erstellt!");
//			}
//			else
//			{
//				System.out.println("Fehler");
//			}
//			
			File einzelnerOrdner = new File("Benutzerdaten\\" + benutzername + "\\");
			
			if(einzelnerOrdner.mkdir() == true)
			{
				System.out.println("Ordner wurde erstellt!");
			}
			else
			{
				System.out.println("Fehler");
			}
			
			out = new BufferedWriter(new FileWriter("Benutzerdaten\\" + benutzername + "\\anmeldedaten.txt"));
			
			String zeile = null;
				
			try
			{
				verschlüsseltesPasswort = md.digest(passwort.getBytes(StandardCharsets.UTF_8));
				
				out.write(benutzername + ";" + Base64.getEncoder().encodeToString(verschlüsseltesPasswort));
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
					loginGUI.getLblFehlermeldung().setText("");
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