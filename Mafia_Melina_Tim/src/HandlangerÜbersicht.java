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
import javax.swing.UIManager;
import javax.swing.border.TitledBorder;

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
	private JLabel lblVerteidigung;
	private JComboBox comboBoxWaffe;
	private JComboBox comboBoxArmor;
	private JComboBox comboBoxExtra;
	private JLabel lblItemBild_Waffe;
	private JLabel lblItemBild_Armor;
	private JLabel lblItemBild_Extra;
	private JLabel lblAngriffBasis;
	private JLabel lblVerteidigungBasis;
	private JLabel lblAngriffItem;
	private JLabel lblAngriffItem_Wert;
	private JLabel lblVerteidigungItem;
	private JLabel lblVerteidigungItem_Wert;
	private JLabel lblExtraItem;
	private JLabel lblExtraItem_Wert;
	private JPanel panelWaffe;
	private JPanel panelArmor;
	private JPanel panelExtra;

	public HandlangerÜbersicht(Controller controller)
	{
		initialize();

		this.controller = controller;
	}

	private void initialize()
	{
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 560, 375);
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
		contentPane.add(getLblVerteidigung());
		contentPane.add(getPanelWaffe());
		contentPane.add(getPanelExtra());
		contentPane.add(getPanelArmor());
		contentPane.add(getLblAngriffBasis());
		contentPane.add(getLblVerteidigungBasis());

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
			listHandlanger.setBounds(10, 10, 170, 320);
		}
		return listHandlanger;
	}

	protected JTextField getTextFieldName()
	{
		if (textFieldName == null) {
			textFieldName = new JTextField();
			textFieldName.setHorizontalAlignment(SwingConstants.CENTER);
			textFieldName.setFont(new Font("Tahoma", Font.BOLD, 11));
			textFieldName.setBounds(190, 8, 345, 20);
			textFieldName.setColumns(10);
		}
		return textFieldName;
	}

	protected JLabel getLblSeltenheit()
	{
		if (lblSeltenheit == null) {
			lblSeltenheit = new JLabel("");
			lblSeltenheit.setHorizontalAlignment(SwingConstants.CENTER);
			lblSeltenheit.setBounds(300, 39, 235, 14);
		}
		return lblSeltenheit;
	}
	protected JLabel getLblBild() {
		if (lblBild == null) {
			lblBild = new JLabel("Profilbild konnte nicht gefunden werden");
			lblBild.setIcon(new ImageIcon("H:\\Default.png"));
			lblBild.setBounds(200, 40, 100, 100);
		}
		return lblBild;
	}
	protected JLabel getLblHP() {
		if (lblHP == null) {
			lblHP = new JLabel("0");
			lblHP.setBounds(375, 85, 45, 15);
		}
		return lblHP;
	}
	protected JLabel getLblMaxHP() {
		if (lblMaxHP == null) {
			lblMaxHP = new JLabel("100");
			lblMaxHP.setHorizontalAlignment(SwingConstants.TRAILING);
			lblMaxHP.setBounds(445, 85, 40, 15);
		}
		return lblMaxHP;
	}
	protected JLabel getLblBackslash() {
		if (lblBackslash == null) {
			lblBackslash = new JLabel("/");
			lblBackslash.setHorizontalAlignment(SwingConstants.CENTER);
			lblBackslash.setBounds(410, 85, 35, 14);
		}
		return lblBackslash;
	}
	protected JProgressBar getProgressBar() {
		if (progressBar == null) {
			progressBar = new JProgressBar();
			progressBar.setForeground(new Color(255, 0, 0));
			progressBar.setValue(50);
			progressBar.setBounds(370, 65, 120, 14);
		}
		return progressBar;
	}
	protected JLabel getLblAngriff() {
		if (lblAngriff == null) {
			lblAngriff = new JLabel("Angriff:");
			lblAngriff.setHorizontalAlignment(SwingConstants.TRAILING);
			lblAngriff.setBounds(310, 105, 100, 15);
		}
		return lblAngriff;
	}
	protected JLabel getLblVerteidigung() {
		if (lblVerteidigung == null) {
			lblVerteidigung = new JLabel("Verteidigung:");
			lblVerteidigung.setHorizontalAlignment(SwingConstants.TRAILING);
			lblVerteidigung.setBounds(310, 125, 100, 15);
		}
		return lblVerteidigung;
	}
	protected JComboBox getComboBoxWaffe() {
		if (comboBoxWaffe == null) {
			comboBoxWaffe = new JComboBox();
			comboBoxWaffe.setBounds(5, 15, 95, 22);
		}
		return comboBoxWaffe;
	}
	protected JComboBox getComboBoxArmor() {
		if (comboBoxArmor == null) {
			comboBoxArmor = new JComboBox();
			comboBoxArmor.setBounds(5, 15, 95, 22);
		}
		return comboBoxArmor;
	}
	protected JComboBox getComboBoxExtra() {
		if (comboBoxExtra == null) {
			comboBoxExtra = new JComboBox();
			comboBoxExtra.setBounds(5, 15, 95, 22);
		}
		return comboBoxExtra;
	}
	protected JLabel getLblItemBild_Waffe() {
		if (lblItemBild_Waffe == null) {
			lblItemBild_Waffe = new JLabel("Item-Bild Waffe");
			lblItemBild_Waffe.setBounds(5, 80, 95, 95);
			lblItemBild_Waffe.setBorder(UIManager.getBorder("List.focusCellHighlightBorder"));
		}
		return lblItemBild_Waffe;
	}
	protected JLabel getLblItemBild_Armor() {
		if (lblItemBild_Armor == null) {
			lblItemBild_Armor = new JLabel("Item-Bild Rüstung");
			lblItemBild_Armor.setBounds(5, 80, 95, 95);
			lblItemBild_Armor.setBorder(UIManager.getBorder("List.focusCellHighlightBorder"));
		}
		return lblItemBild_Armor;
	}
	protected JLabel getLblItemBild_Extra() {
		if (lblItemBild_Extra == null) {
			lblItemBild_Extra = new JLabel("Item-Bild Extra");
			lblItemBild_Extra.setBounds(5, 80, 95, 95);
			lblItemBild_Extra.setBorder(UIManager.getBorder("List.focusCellHighlightBorder"));
		}
		return lblItemBild_Extra;
	}
	protected JLabel getLblAngriffBasis() {
		if (lblAngriffBasis == null) {
			lblAngriffBasis = new JLabel("0");
			lblAngriffBasis.setBounds(415, 105, 45, 15);
		}
		return lblAngriffBasis;
	}
	protected JLabel getLblVerteidigungBasis() {
		if (lblVerteidigungBasis == null) {
			lblVerteidigungBasis = new JLabel("0");
			lblVerteidigungBasis.setBounds(415, 125, 45, 15);
		}
		return lblVerteidigungBasis;
	}
	protected JLabel getLblAngriffItem() {
		if (lblAngriffItem == null) {
			lblAngriffItem = new JLabel("Angriff:");
			lblAngriffItem.setBounds(5, 45, 46, 14);
		}
		return lblAngriffItem;
	}
	protected JLabel getLblAngriffItem_Wert() {
		if (lblAngriffItem_Wert == null) {
			lblAngriffItem_Wert = new JLabel("+   0");
			lblAngriffItem_Wert.setBounds(5, 65, 46, 14);
		}
		return lblAngriffItem_Wert;
	}
	protected JLabel getLblVerteidigungItem() {
		if (lblVerteidigungItem == null) {
			lblVerteidigungItem = new JLabel("Verteidigung:");
			lblVerteidigungItem.setBounds(5, 45, 95, 14);
		}
		return lblVerteidigungItem;
	}
	protected JLabel getLblVerteidigungItem_Wert() {
		if (lblVerteidigungItem_Wert == null) {
			lblVerteidigungItem_Wert = new JLabel("+   0");
			lblVerteidigungItem_Wert.setBounds(5, 65, 46, 14);
		}
		return lblVerteidigungItem_Wert;
	}
	protected JLabel getLblExtraItem() {
		if (lblExtraItem == null) {
			lblExtraItem = new JLabel("Heilung:");
			lblExtraItem.setBounds(5, 45, 46, 14);
		}
		return lblExtraItem;
	}
	protected JLabel getLblExtraItem_Wert() {
		if (lblExtraItem_Wert == null) {
			lblExtraItem_Wert = new JLabel("+   0");
			lblExtraItem_Wert.setBounds(5, 65, 46, 14);
		}
		return lblExtraItem_Wert;
	}
	protected JPanel getPanelWaffe() {
		if (panelWaffe == null) {
			panelWaffe = new JPanel();
			panelWaffe.setBorder(new TitledBorder(null, "Waffe", TitledBorder.LEADING, TitledBorder.TOP, null, null));
			panelWaffe.setBounds(190, 150, 110, 180);
			panelWaffe.setLayout(null);
			panelWaffe.add(getComboBoxWaffe());
			panelWaffe.add(getLblItemBild_Waffe());
			panelWaffe.add(getLblAngriffItem());
			panelWaffe.add(getLblAngriffItem_Wert());
		}
		return panelWaffe;
	}
	protected JPanel getPanelArmor() {
		if (panelArmor == null) {
			panelArmor = new JPanel();
			panelArmor.setBorder(new TitledBorder(null, "Rüstung", TitledBorder.LEADING, TitledBorder.TOP, null, null));
			panelArmor.setBounds(310, 150, 110, 180);
			panelArmor.setLayout(null);
			panelArmor.add(getComboBoxExtra());
			panelArmor.add(getLblItemBild_Armor());
			panelArmor.add(getLblVerteidigungItem());
			panelArmor.add(getLblVerteidigungItem_Wert());
		}
		return panelArmor;
	}
	protected JPanel getPanelExtra() {
		if (panelExtra == null) {
			panelExtra = new JPanel();
			panelExtra.setBorder(new TitledBorder(null, "Heilung", TitledBorder.LEADING, TitledBorder.TOP, null, null));
			panelExtra.setBounds(430, 150, 110, 180);
			panelExtra.setLayout(null);
			panelExtra.add(getComboBoxArmor());
			panelExtra.add(getLblItemBild_Extra());
			panelExtra.add(getLblExtraItem());
			panelExtra.add(getLblExtraItem_Wert());
		}
		return panelExtra;
	}
}
