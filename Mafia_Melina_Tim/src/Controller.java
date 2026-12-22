import java.util.ArrayList;
import java.nio.file.FileSystems;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Scanner;
import java.awt.Color;
import java.awt.Image;
import java.io.*;

import javax.swing.DefaultComboBoxModel;
import javax.swing.DefaultListModel;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.border.LineBorder;
import javax.swing.JFileChooser;

public class Controller
{
	private DefaultComboBoxModel<String> darkmodeBox = new DefaultComboBoxModel();
	
	private DefaultListModel<Handlanger> handlangerListBox = new DefaultListModel();
	private DefaultListModel<Boss> bossListBox = new DefaultListModel();
	
	private DefaultComboBoxModel<Waffe> waffenComboBox = new DefaultComboBoxModel();
	private DefaultComboBoxModel<Armor> armorComboBox = new DefaultComboBoxModel();
	private DefaultComboBoxModel<Extras> extrasComboBox = new DefaultComboBoxModel();
	
	private ArrayList<Handlanger> handlangerList = new ArrayList();
	private ArrayList<Boss> bossList = new ArrayList();
	
	private ArrayList<Waffe> waffeList = new ArrayList();
	private ArrayList<Armor> armorList = new ArrayList();
	private ArrayList<Extras> extrasList = new ArrayList();
	
	private GUI gui;
	private HandlangerÜbersicht hü;
	
	public Controller()
	{
		this.gui = new GUI(this);
		this.hü = new HandlangerÜbersicht(this);

		HandlangerUndBosseEinlesen();
		
		setzeModels();
		aktualisieren();
		
//		handlangerList.add(new Handlanger(0, "Herr Mark", "H:\\Twitch-Logo.png", 100, 100, 100, 100));
//		handlangerList.add(new Handlanger(1, "Herr Wolf", "H:\\Twitch-Logo.png", 76, 10, 20, 125));
//		handlangerList.add(new Handlanger(2, "Tim", "H:\\Twitch-Logo.png", 150, 20, 25, 150));
//		handlangerList.add(new Handlanger(3, "Frau Schätzlein", "H:\\Twitch-Logo.png", 100, 100, 100, 100));
//		handlangerList.add(new Handlanger(4, "Herr Wirthmann", "H:\\Twitch-Logo.png", 100, 100, 100, 100));
//		handlangerList.add(new Handlanger(5, "Herr Plonka", "H:\\Twitch-Logo.png", 100, 100, 100, 100));
//		handlangerList.add(new Handlanger(6, "Melina", "H:\\Twitch-Logo.png", 100, 100, 100, 100));
		
	}
	
	public void aktualisieren()
	{
		for(Handlanger h : handlangerList)
		{
			handlangerListBox.addElement(h);
		}
		
		for(Boss b : bossList)
		{
			bossListBox.addElement(b);
		}
		
		for(Waffe w : waffeList)
		{
			waffenComboBox.addElement(w);
		}
		
		for(Armor a : armorList)
		{
			armorComboBox.addElement(a);
		}
		
		for(Extras e : extrasList)
		{
			extrasComboBox.addElement(e);
		}
	}
	
	public void setzeModels()
	{
		gui.getComboBoxDarkmode().setModel(darkmodeBox);
		
		darkmodeBox.addElement("Hell");
		darkmodeBox.addElement("Dunkel");
		
		gui.getListBoxBosse().setModel(bossListBox);

		hü.getListHandlanger().setModel(handlangerListBox);
		
		hü.getComboBoxWaffe().setModel(waffenComboBox);
		hü.getComboBoxArmor().setModel(armorComboBox);
		hü.getComboBoxExtra().setModel(extrasComboBox);
	}
	
	public void HandlangerUndBosseEinlesen()
	{
		ReadFigur readFigur = new ReadFigur();
		
		readFigur.ReadHandlanger(handlangerList);
		readFigur.ReadBoss(bossList);
	}
	
	public void HandlangerÜbersichtÖffnen()
	{
		hü.setVisible(true);
	}
	
	public void HandlangerAnzeigen(Handlanger h)
	{
		ImageIcon bild = new ImageIcon(h.bild);
		Image profilBild = bild.getImage().getScaledInstance(100, 100, Image.SCALE_SMOOTH);
		
		hü.getTextFieldName().setText(h.getName());
		
		SeltenheitSetzen(h.getSeltenheit());
		
		hü.getProgressBar().setMaximum(h.getMaxHp());
		hü.getProgressBar().setValue(h.getHp());
		hü.getLblHP().setText(String.valueOf(h.getHp()));
		hü.getLblMaxHP().setText(String.valueOf(h.getMaxHp()));
		
		hü.getLblAngriffBasis().setText(String.valueOf(h.getDamage()));
		hü.getLblVerteidigungBasis().setText(String.valueOf(h.getDefense()));
		
		hü.getLblBild().setIcon(new ImageIcon(profilBild));
	}
	
	public void SeltenheitSetzen(int seltenIndex)
	{
		String[] seltenheiten = {"Gewöhnlich", "Ungewöhnlich", "Selten", "Episch", "Legendär", "Mystisch", "Geheim"};
		
		hü.getLblSeltenheit().setText(seltenheiten[seltenIndex]);
		
		if(seltenIndex == 0)
		{
			hü.getLblSeltenheit().setForeground(new Color(190, 190, 190));
		}
		else if(seltenIndex == 1)
		{
			hü.getLblSeltenheit().setForeground(new Color(0, 255, 127));
		}
		else if(seltenIndex == 2)
		{
			hü.getLblSeltenheit().setForeground(new Color(30, 144, 255));
		}
		else if(seltenIndex == 3)
		{
			hü.getLblSeltenheit().setForeground(new Color(191, 62, 255));
		}
		else if(seltenIndex == 4)
		{
			hü.getLblSeltenheit().setForeground(new Color(255, 215, 0));
		}
		else if(seltenIndex == 5)
		{
			hü.getLblSeltenheit().setForeground(new Color(255, 62, 150));
		}
		else if(seltenIndex == 6)
		{
			hü.getLblSeltenheit().setForeground(new Color(0, 255, 255));
		}
	}
}