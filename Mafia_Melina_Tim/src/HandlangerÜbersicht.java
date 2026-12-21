import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JList;
import javax.swing.JTextField;
import java.awt.Font;
import javax.swing.JLabel;
import javax.swing.event.ListSelectionListener;
import javax.swing.event.ListSelectionEvent;
import javax.swing.SwingConstants;
import javax.swing.text.html.ImageView;
import javax.swing.text.Element;
import java.awt.Toolkit;
import javax.swing.ImageIcon;
import javax.swing.JSlider;
import javax.swing.JProgressBar;
import java.awt.Color;
import javax.swing.JComboBox;

public class HandlangerÜbersicht extends JFrame
{

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JList listHandlanger;

	private Controller controller;
	private JTextField textFieldName;
	private JLabel lblSeltenheit;
	private JLabel lblBild;
	private JLabel lblHP;
	private JLabel lblMaxHP;
	private JLabel lblBackslash;
	private JProgressBar progressBar;
	private JLabel lblAngriff;
	private JLabel lblNewLabel;
	private JComboBox comboBox;
	private JComboBox comboBox_1;
	private JComboBox comboBox_2;
	private JLabel lblItemBild_1;
	private JLabel lblItemBild_2;
	private JLabel lblItemBild_3;

	public HandlangerÜbersicht(Controller controller)
	{
		initialize();

		this.controller = controller;
	}

	private void initialize()
	{
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 450, 315);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		contentPane.add(getListHandlanger());
		contentPane.add(getTextFieldName());
		contentPane.add(getLblSeltenheit());
		contentPane.add(getLblBild());
		contentPane.add(getLblHP());
		contentPane.add(getLblMaxHP());
		contentPane.add(getLblBackslash());
		contentPane.add(getProgressBar());
		contentPane.add(getLblAngriff());
		contentPane.add(getLblNewLabel());
		contentPane.add(getComboBox());
		contentPane.add(getComboBox_1());
		contentPane.add(getComboBox_2());
		contentPane.add(getLblItemBild_1());
		contentPane.add(getLblItemBild_2());
		contentPane.add(getLblItemBild_3());

		setVisible(false);
	}

	protected JList getListHandlanger()
	{
		if (listHandlanger == null) {
			listHandlanger = new JList();
			listHandlanger.addListSelectionListener(new ListSelectionListener()
			{
				public void valueChanged(ListSelectionEvent e)
				{
					controller.HandlangerAnzeigen((Handlanger)getListHandlanger().getSelectedValue());
				}
			});
			listHandlanger.setBounds(10, 10, 170, 240);
		}
		return listHandlanger;
	}

	protected JTextField getTextFieldName()
	{
		if (textFieldName == null) {
			textFieldName = new JTextField();
			textFieldName.setHorizontalAlignment(SwingConstants.CENTER);
			textFieldName.setFont(new Font("Tahoma", Font.BOLD, 11));
			textFieldName.setBounds(190, 8, 235, 20);
			textFieldName.setColumns(10);
		}
		return textFieldName;
	}

	protected JLabel getLblSeltenheit()
	{
		if (lblSeltenheit == null) {
			lblSeltenheit = new JLabel("");
			lblSeltenheit.setHorizontalAlignment(SwingConstants.CENTER);
			lblSeltenheit.setBounds(310, 39, 114, 14);
		}
		return lblSeltenheit;
	}
	protected JLabel getLblBild() {
		if (lblBild == null) {
			lblBild = new JLabel("Profilbild konnte nicht gefunden werden");
			lblBild.setIcon(new ImageIcon("H:\\Default.png"));
			lblBild.setBounds(200, 39, 100, 100);
		}
		return lblBild;
	}
	protected JLabel getLblHP() {
		if (lblHP == null) {
			lblHP = new JLabel("0");
			lblHP.setBounds(310, 80, 46, 14);
		}
		return lblHP;
	}
	protected JLabel getLblMaxHP() {
		if (lblMaxHP == null) {
			lblMaxHP = new JLabel("100");
			lblMaxHP.setHorizontalAlignment(SwingConstants.TRAILING);
			lblMaxHP.setBounds(378, 80, 40, 14);
		}
		return lblMaxHP;
	}
	protected JLabel getLblBackslash() {
		if (lblBackslash == null) {
			lblBackslash = new JLabel("/");
			lblBackslash.setHorizontalAlignment(SwingConstants.CENTER);
			lblBackslash.setBounds(343, 80, 35, 14);
		}
		return lblBackslash;
	}
	protected JProgressBar getProgressBar() {
		if (progressBar == null) {
			progressBar = new JProgressBar();
			progressBar.setForeground(new Color(255, 0, 0));
			progressBar.setValue(50);
			progressBar.setBounds(304, 64, 120, 14);
		}
		return progressBar;
	}
	protected JLabel getLblAngriff() {
		if (lblAngriff == null) {
			lblAngriff = new JLabel("Angriff:");
			lblAngriff.setHorizontalAlignment(SwingConstants.TRAILING);
			lblAngriff.setBounds(332, 105, 46, 14);
		}
		return lblAngriff;
	}
	protected JLabel getLblNewLabel() {
		if (lblNewLabel == null) {
			lblNewLabel = new JLabel("Verteidigung:");
			lblNewLabel.setHorizontalAlignment(SwingConstants.TRAILING);
			lblNewLabel.setBounds(308, 125, 70, 14);
		}
		return lblNewLabel;
	}
	protected JComboBox getComboBox() {
		if (comboBox == null) {
			comboBox = new JComboBox();
			comboBox.setBounds(190, 150, 75, 22);
		}
		return comboBox;
	}
	protected JComboBox getComboBox_1() {
		if (comboBox_1 == null) {
			comboBox_1 = new JComboBox();
			comboBox_1.setBounds(350, 150, 75, 22);
		}
		return comboBox_1;
	}
	protected JComboBox getComboBox_2() {
		if (comboBox_2 == null) {
			comboBox_2 = new JComboBox();
			comboBox_2.setBounds(270, 150, 75, 22);
		}
		return comboBox_2;
	}
	protected JLabel getLblItemBild_1() {
		if (lblItemBild_1 == null) {
			lblItemBild_1 = new JLabel("Item-Bild 1");
			lblItemBild_1.setBounds(190, 183, 75, 75);
		}
		return lblItemBild_1;
	}
	protected JLabel getLblItemBild_2() {
		if (lblItemBild_2 == null) {
			lblItemBild_2 = new JLabel("Item-Bild 2");
			lblItemBild_2.setBounds(270, 183, 75, 75);
		}
		return lblItemBild_2;
	}
	protected JLabel getLblItemBild_3() {
		if (lblItemBild_3 == null) {
			lblItemBild_3 = new JLabel("Item-Bild 3");
			lblItemBild_3.setBounds(350, 183, 75, 75);
		}
		return lblItemBild_3;
	}
}
