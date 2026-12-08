import java.awt.Color;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JEditorPane;
import javax.swing.JComboBox;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class GUI extends JFrame
{

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;

	private Controller controller;
	private JComboBox comboBoxDarkmode;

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
					if(comboBoxDarkmode.getSelectedItem().equals("Dunkel") == true)
					{
						contentPane.setBackground(Color.black);
					}
					else if(comboBoxDarkmode.getSelectedItem().equals("Hell") == true)
					{
						contentPane.setBackground(Color.WHITE);
					}
				}
			});
			comboBoxDarkmode.setBounds(794, 11, 80, 22);
		}
		return comboBoxDarkmode;
	}
}
