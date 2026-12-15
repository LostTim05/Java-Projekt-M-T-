import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.Color;
import javax.swing.SwingConstants;

public class Login extends JFrame
{
	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JLabel lblBenutzername;
	private JLabel lblPasswort;
	private JTextField textFieldBenutzername;
	private JTextField textFieldPasswort;
	private JButton btnAnmelden;

	private Controller controller;
	private JLabel lblFehlermeldung;

	public Login(Controller controller)
	{
		this.controller = controller;

		initialize();
	}

	private void initialize()
	{
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		contentPane.add(getLblBenutzername());
		contentPane.add(getLblPasswort());
		contentPane.add(getTextFieldBenutzername());
		contentPane.add(getTextFieldPasswort());
		contentPane.add(getBtnAnmelden());
		contentPane.add(getLblFehlermeldung());
		
		setVisible(true);
	}

	protected JLabel getLblBenutzername()
	{
		if (lblBenutzername == null) {
			lblBenutzername = new JLabel("Benutzername:");
			lblBenutzername.setHorizontalAlignment(SwingConstants.TRAILING);
			lblBenutzername.setBounds(83, 91, 120, 15);
		}
		return lblBenutzername;
	}

	protected JLabel getLblPasswort()
	{
		if (lblPasswort == null) {
			lblPasswort = new JLabel("Passwort:");
			lblPasswort.setHorizontalAlignment(SwingConstants.TRAILING);
			lblPasswort.setBounds(83, 117, 120, 15);
		}
		return lblPasswort;
	}

	protected JTextField getTextFieldBenutzername()
	{
		if (textFieldBenutzername == null) {
			textFieldBenutzername = new JTextField();
			textFieldBenutzername.setBounds(212, 88, 100, 20);
			textFieldBenutzername.setColumns(10);
		}
		return textFieldBenutzername;
	}

	protected JTextField getTextFieldPasswort()
	{
		if (textFieldPasswort == null) {
			textFieldPasswort = new JTextField();
			textFieldPasswort.setBounds(212, 114, 100, 20);
			textFieldPasswort.setColumns(10);
		}
		return textFieldPasswort;
	}

	protected JButton getBtnAnmelden()
	{
		if (btnAnmelden == null) {
			btnAnmelden = new JButton("Anmelden");
			btnAnmelden.addActionListener(new ActionListener()
			{
				public void actionPerformed(ActionEvent e)
				{
					controller.LoginVersuch(getTextFieldBenutzername().getText(), getTextFieldPasswort().getText());
				}
			});
			btnAnmelden.setBounds(173, 143, 100, 25);
		}
		return btnAnmelden;
	}

	protected JLabel getLblFehlermeldung()
	{
		if (lblFehlermeldung == null) {
			lblFehlermeldung = new JLabel("");
			lblFehlermeldung.setHorizontalAlignment(SwingConstants.CENTER);
			lblFehlermeldung.setForeground(new Color(255, 0, 0));
			lblFehlermeldung.setBounds(22, 179, 390, 15);
		}
		return lblFehlermeldung;
	}
}
