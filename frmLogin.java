import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class frmLogin extends JFrame implements ActionListener 
{
    String myUser = "admin"; 
    String myPass = "123";
    String securityAnswer = ""; 

    JTextField txtUser;
    JPasswordField txtPass;
    JButton btnLogin, btnExit, btnForgot;

    public frmLogin() 
{
        setTitle("Library Login");
        setSize(400, 380);
        setLayout(new BorderLayout());
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JPanel pnlHeader = new JPanel();
        pnlHeader.setBackground(new Color(101, 67, 33)); 
        pnlHeader.setPreferredSize(new Dimension(0, 80));
        JLabel lblTitle = new JLabel("LIBRARIAN ACCESS");
        lblTitle.setForeground(Color.WHITE);
        lblTitle.setFont(new Font("Serif", Font.BOLD, 26));
        pnlHeader.add(lblTitle);

        JPanel pnlForm = new JPanel(new GridBagLayout());
        pnlForm.setBackground(new Color(245, 245, 220)); 
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        txtUser = new JTextField(15);
        txtPass = new JPasswordField(15);

        btnLogin = new JButton("LOGIN");
        btnLogin.setBackground(new Color(46, 204, 113)); 
        btnLogin.setForeground(Color.BLACK);             
        btnLogin.setFont(new Font("Segoe UI", Font.PLAIN, 12)); 
        btnLogin.setFocusPainted(false);
        btnLogin.addActionListener(this);

        btnExit = new JButton("EXIT");
        btnExit.setBackground(new Color(231, 76, 60));  
        btnExit.setForeground(Color.BLACK);            
        btnExit.setFont(new Font("Segoe UI", Font.PLAIN, 12)); 
        btnExit.setFocusPainted(false);
        btnExit.addActionListener(this);

        btnForgot = new JButton("Change Password?");
        btnForgot.setForeground(new Color(101, 67, 33));
        btnForgot.setBorderPainted(false);
        btnForgot.setContentAreaFilled(false);
        btnForgot.addActionListener(this);

        gbc.gridx = 0; gbc.gridy = 0; pnlForm.add(new JLabel("Username:"), gbc);
        gbc.gridx = 1; pnlForm.add(txtUser, gbc);
        gbc.gridx = 0; gbc.gridy = 1; pnlForm.add(new JLabel("Password:"), gbc);
        gbc.gridx = 1; pnlForm.add(txtPass, gbc);
        
        JPanel pnlBtns = new JPanel(new GridLayout(1, 2, 10, 0));
        pnlBtns.setOpaque(false);
        pnlBtns.add(btnLogin);
        pnlBtns.add(btnExit);

        gbc.gridx = 0; gbc.gridy = 2; gbc.gridwidth = 2;
        pnlForm.add(pnlBtns, gbc);
        
        gbc.gridy = 3;
        pnlForm.add(btnForgot, gbc);

        add(pnlHeader, BorderLayout.NORTH);
        add(pnlForm, BorderLayout.CENTER);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) 
{
        if (e.getSource() == btnLogin) 
{
            String u = txtUser.getText();
            String p = new String(txtPass.getPassword());
            if (u.equals(myUser) && p.equals(myPass)) 
{
                new PrjLibrarySystem();
                this.dispose();
            } else 
{
                JOptionPane.showMessageDialog(this, "Incorrect Credentials!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } else if (e.getSource() == btnExit) 
{
            System.exit(0);
        } else if (e.getSource() == btnForgot) 
{
            String ans = JOptionPane.showInputDialog(this, "Security Question: Paboritong color?");
            if (ans != null && !ans.trim().isEmpty()) 
{
                String newPass = JOptionPane.showInputDialog(this, "Verification Success!\nEnter New Password:");
                if (newPass != null && !newPass.trim().isEmpty()) 
{
                    myPass = newPass; 
                    JOptionPane.showMessageDialog(this, "Password Changed Successfully!");
                }
            } else if (ans != null) 
{
                JOptionPane.showMessageDialog(this, "Palihog butangi og tubag!", "Warning", JOptionPane.WARNING_MESSAGE);
            }
        }
    }

    public static void main(String[] args) 
{ 
        new frmLogin(); 
    }
}