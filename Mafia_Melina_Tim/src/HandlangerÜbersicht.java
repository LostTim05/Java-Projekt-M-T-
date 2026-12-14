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

public class HandlangerÜbersicht extends JFrame
{

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JList listHandlanger;

	private Controller controller;
	private JTextField textFieldName;
	private JTextField textFieldHP;
	private JTextField textFieldMaxHP;
	private JLabel lblBackslash;
	private JLabel lblSeltenheit;
	private JLabel lblBild;

	public HandlangerÜbersicht(Controller controller)
	{
		initialize();

		this.controller = controller;
	}

	private void initialize()
	{
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		contentPane.add(getListHandlanger());
		contentPane.add(getTextFieldName());
		contentPane.add(getTextFieldHP());
		contentPane.add(getTextFieldMaxHP());
		contentPane.add(getLblBackslash());
		contentPane.add(getLblSeltenheit());
		contentPane.add(getLblBild());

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
			textFieldName.setBounds(190, 8, 234, 20);
			textFieldName.setColumns(10);
		}
		return textFieldName;
	}

	protected JTextField getTextFieldHP()
	{
		if (textFieldHP == null) {
			textFieldHP = new JTextField();
			textFieldHP.setBounds(333, 62, 35, 20);
			textFieldHP.setColumns(10);
		}
		return textFieldHP;
	}

	protected JTextField getTextFieldMaxHP()
	{
		if (textFieldMaxHP == null) {
			textFieldMaxHP = new JTextField();
			textFieldMaxHP.setBounds(389, 62, 35, 20);
			textFieldMaxHP.setColumns(10);
		}
		return textFieldMaxHP;
	}

	protected JLabel getLblBackslash()
	{
		if (lblBackslash == null) {
			lblBackslash = new JLabel("/");
			lblBackslash.setBounds(378, 65, 35, 14);
		}
		return lblBackslash;
	}

	protected JLabel getLblSeltenheit()
	{
		if (lblSeltenheit == null) {
			lblSeltenheit = new JLabel("");
			lblSeltenheit.setBounds(349, 37, 46, 14);
		}
		return lblSeltenheit;
	}
	protected JLabel getLblBild() {
		if (lblBild == null) {
			lblBild = new JLabel("New label");
			lblBild.setIcon(new ImageIcon("H:\\Twitch-Logo.png"));
			lblBild.setBounds(200, 39, 100, 100);
		}
		return lblBild;
	}
}
