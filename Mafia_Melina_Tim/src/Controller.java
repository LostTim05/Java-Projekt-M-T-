import java.util.ArrayList;
import java.nio.file.FileSystems;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Scanner;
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
	
	private ArrayList<Handlanger> handlangerList = new ArrayList();
	private ArrayList<Boss> bossList = new ArrayList();
	
	private GUI gui;
	private HandlangerÜbersicht hü;
	
	public Controller()
	{
		this.gui = new GUI(this);
		this.hü = new HandlangerÜbersicht(this);
		
		setzeModels();
		
		handlangerList.add(new Handlanger("Tim", "H:\\Twitch-Logo.png", 100, 100, 100, 100, "Selten"));
		
		aktualisieren();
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
	}
	
	public void setzeModels()
	{
		ImageIcon test1 = new ImageIcon("H:\\Twitch-Logo.png");
		Image test2 = test1.getImage().getScaledInstance(100, 100, Image.SCALE_SMOOTH);
		
		hü.getLblBild().setIcon(new ImageIcon(test2));
		
		gui.getComboBoxDarkmode().setModel(darkmodeBox);
		
		darkmodeBox.addElement("Hell");
		darkmodeBox.addElement("Dunkel");
		
		gui.getListBoxBosse().setModel(bossListBox);

		hü.getListHandlanger().setModel(handlangerListBox);
	}
	
	public void HandlangerÜbersichtÖffnen()
	{
		hü.setVisible(true);
	}
	
	public void HandlangerAnzeigen(Handlanger h)
	{
		hü.getTextFieldName().setText(h.getName());
		
		hü.getLblSeltenheit().setText(h.getSeltenheit());
		
		hü.getTextFieldHP().setText(String.valueOf(h.getHp()));
		hü.getTextFieldMaxHP().setText(String.valueOf(h.getMaxHp()));
		
		//hü.getFrame().setIconImage(getI);
	}
}