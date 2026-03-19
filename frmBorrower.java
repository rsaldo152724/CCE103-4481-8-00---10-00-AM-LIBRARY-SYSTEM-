import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

public class frmBorrower extends JFrame implements ActionListener 
{
    Container con;
    JLabel lblBanner, lblBorrowerID, lblName, lblEmail, lblPhone;
    JTextField txtBorrowerID, txtName, txtEmail, txtPhone;
    JButton btnAdd, btnUpdate, btnDelete, btnView;
    JTable tblBorrowers;
    JScrollPane scrollPane;
    DefaultTableModel model;

    static ArrayList<BorrowerRecord> borrowerList = new ArrayList<>();

    String[] header = {"Borrower ID", "Name", "Email", "Phone"};

    public frmBorrower() 
{
        con = getContentPane();
        con.setLayout(null);

        lblBanner = new JLabel("Borrower Management", JLabel.CENTER);
        lblBanner.setFont(new Font("Serif", Font.BOLD, 20));
        lblBanner.setOpaque(true);
        lblBanner.setBackground(new Color(210, 180, 140));
        lblBanner.setBounds(20, 10, 1085, 30);
        con.add(lblBanner);

        lblBorrowerID = new JLabel("Borrower ID:");
        lblBorrowerID.setBounds(50, 60, 100, 30);
        con.add(lblBorrowerID);

        txtBorrowerID = new JTextField();
        txtBorrowerID.setBounds(150, 60, 200, 30);
        con.add(txtBorrowerID);

        lblName = new JLabel("Name:");
        lblName.setBounds(400, 60, 100, 30);
        con.add(lblName);

        txtName = new JTextField();
        txtName.setBounds(500, 60, 200, 30);
        con.add(txtName);

        lblEmail = new JLabel("Email:");
        lblEmail.setBounds(750, 60, 100, 30);
        con.add(lblEmail);

        txtEmail = new JTextField();
        txtEmail.setBounds(850, 60, 200, 30);
        con.add(txtEmail);

        lblPhone = new JLabel("Phone:");
        lblPhone.setBounds(50, 100, 100, 30);
        con.add(lblPhone);

        txtPhone = new JTextField();
        txtPhone.setBounds(150, 100, 200, 30);
        con.add(txtPhone);

        btnAdd = new JButton("Add");
        btnAdd.setBounds(50, 150, 100, 30);
        con.add(btnAdd);

        btnUpdate = new JButton("Update");
        btnUpdate.setBounds(160, 150, 100, 30);
        con.add(btnUpdate);

        btnDelete = new JButton("Delete");
        btnDelete.setBounds(270, 150, 100, 30);
        con.add(btnDelete);

        btnView = new JButton("View");
        btnView.setBounds(380, 150, 100, 30);
        con.add(btnView);

        btnAdd.addActionListener(this);
        btnUpdate.addActionListener(this);
        btnDelete.addActionListener(this);
        btnView.addActionListener(this);

        model = new DefaultTableModel(header, 0);
        tblBorrowers = new JTable(model);
        scrollPane = new JScrollPane(tblBorrowers);
        scrollPane.setBounds(50, 200, 1000, 300);
        con.add(scrollPane);

        for (BorrowerRecord b : borrowerList) {
            model.addRow(new Object[]{b.borrowerID, b.name, b.email, b.phone});
        }

        setTitle("Borrower Management");
        setSize(1150, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) 
{
        if (e.getSource() == btnAdd) 
{
            String borrowerID = txtBorrowerID.getText();
            String name = txtName.getText();
            String email = txtEmail.getText();
            String phone = txtPhone.getText();

            BorrowerRecord record = new BorrowerRecord(borrowerID, name, email, phone);
            borrowerList.add(record);

            model.addRow(new Object[]{borrowerID, name, email, phone});

            txtBorrowerID.setText("");
            txtName.setText("");
            txtEmail.setText("");
            txtPhone.setText("");
        }
        else if (e.getSource() == btnUpdate) 
{
            int row = tblBorrowers.getSelectedRow();
            if (row != -1) 
{
                BorrowerRecord record = borrowerList.get(row);
                record.borrowerID = txtBorrowerID.getText();
                record.name = txtName.getText();
                record.email = txtEmail.getText();
                record.phone = txtPhone.getText();

                model.setValueAt(record.borrowerID, row, 0);
                model.setValueAt(record.name, row, 1);
                model.setValueAt(record.email, row, 2);
                model.setValueAt(record.phone, row, 3);
            }
        }
        else if (e.getSource() == btnDelete) 
{
            int row = tblBorrowers.getSelectedRow();
            if (row != -1) 
{
                borrowerList.remove(row);
                model.removeRow(row);
            }
        }
        else if (e.getSource() == btnView) 
{
            JOptionPane.showMessageDialog(this, "Total Borrowers: " + borrowerList.size());
        }
    }

    public static void main(String[] args) 
{
        new frmBorrower();
    }
}

class BorrowerRecord 
{
    String borrowerID, name, email, phone;

    public BorrowerRecord(String borrowerID, String name, String email, String phone) 
{
        this.borrowerID = borrowerID;
        this.name = name;
        this.email = email;
        this.phone = phone;
    }
}