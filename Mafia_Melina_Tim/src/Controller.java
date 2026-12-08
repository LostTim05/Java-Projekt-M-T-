import java.util.ArrayList;
import java.nio.file.FileSystems;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Scanner;
import java.io.*;

import javax.swing.DefaultComboBoxModel;
import javax.swing.DefaultListModel;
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
	
	private GUI gui;
	
	public Controller()
	{
		this.gui = new GUI(this);
		
		setzeModels();
	}
	
	public void aktualisieren()
	{
		//warum² foo
	}
	
	public void setzeModels()
	{
		gui.getComboBoxDarkmode().setModel(darkmodeBox);
		
		darkmodeBox.addElement("Hell");
		darkmodeBox.addElement("Dunkel");
		
		gui.getListBoxHandlanger().setModel(handlangerListBox);
		gui.getListBoxBosse().setModel(bossListBox);
	}
}