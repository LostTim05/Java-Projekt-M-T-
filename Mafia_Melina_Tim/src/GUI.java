import java.awt.Color;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JEditorPane;
import javax.swing.JComboBox;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JList;
import javax.swing.UIManager;
import javax.swing.JLabel;
import javax.swing.JButton;

public class GUI extends JFrame
{
	// warum
	private static final long serialVersionUID = 1L;
	private JPanel contentPane;

	private Controller controller;
	private JComboBox comboBoxDarkmode;
	private JList listBoxBosse;
	private JLabel lblBosse;
	private JButton btnHandlangerÖffnen;
	private JButton btnShopÖffnen;

	public GUI(Controller controller)
	{
		initialize();

		this.controller = controller;
	}

	private void initialize()
	{
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 900, 600);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		contentPane.add(getComboBoxDarkmode());
		contentPane.add(getListBoxBosse());
		contentPane.add(getLblBosse());
		contentPane.add(getBtnHandlangerÖffnen());
		contentPane.add(getBtnShopÖffnen());

		setVisible(true);
	}

	protected JComboBox getComboBoxDarkmode()
	{
		if (comboBoxDarkmode == null) {
			comboBoxDarkmode = new JComboBox();
			comboBoxDarkmode.addActionListener(new ActionListener()
			{
				public void actionPerformed(ActionEvent e)
				{
					if (comboBoxDarkmode.getSelectedItem().equals("Dunkel") == true) {
						contentPane.setBackground(Color.black);
					} else if (comboBoxDarkmode.getSelectedItem().equals("Hell") == true) {
						contentPane.setBackground(Color.WHITE);
					}
				}
			});
			comboBoxDarkmode.setBounds(741, 11, 133, 22);
		}
		return comboBoxDarkmode;
	}

	protected JList getListBoxBosse()
	{
		if (listBoxBosse == null) {
			listBoxBosse = new JList();
			listBoxBosse.setBorder(UIManager.getBorder("List.focusCellHighlightBorder"));
			listBoxBosse.setBounds(23, 275, 330, 280);
		}
		return listBoxBosse;
	}

	private JLabel getLblBosse()
	{
		if (lblBosse == null) {
			lblBosse = new JLabel("Bosse:");
			lblBosse.setBounds(23, 250, 46, 14);
		}
		return lblBosse;
	}

	protected JButton getBtnHandlangerÖffnen()
	{
		if (btnHandlangerÖffnen == null) {
			btnHandlangerÖffnen = new JButton(
					"<html>\r\nHandlanger-Übersicht<br>\r\n<center>öffnen</center>\r\n</html>");
			btnHandlangerÖffnen.addActionListener(new ActionListener()
			{
				public void actionPerformed(ActionEvent e)
				{
					controller.HandlangerÜbersichtÖffnen();
				}
			});
			btnHandlangerÖffnen.setBounds(23, 11, 200, 70);
		}
		return btnHandlangerÖffnen;
	}
	protected JButton getBtnShopÖffnen() {
		if (btnShopÖffnen == null) {
			btnShopÖffnen = new JButton("<html>\r\n<center>Shop</center>\r\n<center>öffnen</center>\r\n</html>");
			btnShopÖffnen.setBounds(23, 92, 200, 70);
		}
		return btnShopÖffnen;
	}
}
