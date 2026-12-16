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
import javax.swing.JPasswordField;

public class Login extends JFrame
{
	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JLabel lblBenutzername;
	private JLabel lblPasswort;
	private JTextField textFieldBenutzername;
	private JButton btnAnmelden;

	private Controller controller;
	private JLabel lblFehlermeldung;
	private JPasswordField passwordFieldPasswort;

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
		contentPane.add(getBtnAnmelden());
		contentPane.add(getLblFehlermeldung());
		contentPane.add(getPasswordFieldPasswort());
		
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

	protected JButton getBtnAnmelden()
	{
		if (btnAnmelden == null) {
			btnAnmelden = new JButton("Anmelden");
			btnAnmelden.addActionListener(new ActionListener()
			{
				public void actionPerformed(ActionEvent e)
				{					
					controller.LoginVersuch(getTextFieldBenutzername().getText(), String.valueOf(getPasswordFieldPasswort().getPassword()));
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
	private JPasswordField getPasswordFieldPasswort() {
		if (passwordFieldPasswort == null) {
			passwordFieldPasswort = new JPasswordField();
			passwordFieldPasswort.setBounds(212, 114, 100, 20);
		}
		return passwordFieldPasswort;
	}
}
