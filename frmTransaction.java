import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import com.toedter.calendar.JDateChooser;
import static javax.swing.WindowConstants.EXIT_ON_CLOSE;

public class frmTransaction extends JFrame implements ActionListener 
{
    Container con;
    JLabel lblBanner, lblTransactionID, lblBorrowerID, lblBookID, lblDateBorrowed, lblDateReturned;
    JTextField txtTransactionID, txtBorrowerID, txtBookID;
    JButton btnAdd, btnUpdate, btnDelete, btnView;
    JDateChooser borrowChooser, returnChooser;
    JTable tblTransactions;
    JScrollPane scrollPane;
    DefaultTableModel model;

    static ArrayList<TransactionRecord> transactionList = new ArrayList<>();

    String[] header = {"Transaction ID", "Borrower ID", "Book ID", "Date Borrowed", "Date Returned"};

    public frmTransaction() 
{
        con = getContentPane();
        con.setLayout(null);

        lblBanner = new JLabel("Transaction Management", JLabel.CENTER);
        lblBanner.setFont(new Font("Serif", Font.BOLD, 20));
        lblBanner.setOpaque(true);
        lblBanner.setBackground(new Color(176, 196, 222));
        lblBanner.setBounds(20, 10, 1085, 30);
        con.add(lblBanner);

        lblTransactionID = new JLabel("Transaction ID:");
        lblTransactionID.setBounds(50, 60, 120, 30);
        con.add(lblTransactionID);

        txtTransactionID = new JTextField();
        txtTransactionID.setBounds(170, 60, 200, 30);
        con.add(txtTransactionID);

        lblBorrowerID = new JLabel("Borrower ID:");
        lblBorrowerID.setBounds(400, 60, 120, 30);
        con.add(lblBorrowerID);

        txtBorrowerID = new JTextField();
        txtBorrowerID.setBounds(520, 60, 200, 30);
        con.add(txtBorrowerID);

        lblBookID = new JLabel("Book ID:");
        lblBookID.setBounds(750, 60, 120, 30);
        con.add(lblBookID);

        txtBookID = new JTextField();
        txtBookID.setBounds(850, 60, 200, 30);
        con.add(txtBookID);

        lblDateBorrowed = new JLabel("Date Borrowed:");
        lblDateBorrowed.setBounds(50, 100, 120, 30);
        con.add(lblDateBorrowed);

        borrowChooser = new JDateChooser();
        borrowChooser.setBounds(170, 100, 200, 30);
        con.add(borrowChooser);

        lblDateReturned = new JLabel("Date Returned:");
        lblDateReturned.setBounds(400, 100, 120, 30);
        con.add(lblDateReturned);

        returnChooser = new JDateChooser();
        returnChooser.setBounds(520, 100, 200, 30);
        con.add(returnChooser);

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
        tblTransactions = new JTable(model);
        scrollPane = new JScrollPane(tblTransactions);
        scrollPane.setBounds(50, 200, 1000, 300);
        con.add(scrollPane);

        for (TransactionRecord t : transactionList) 
{
            model.addRow(new Object[]{t.getTransactionID(), t.getBorrowerID(), t.getBookID(), t.getDateBorrowed(), t.getDateReturned()});
        }

        tblTransactions.addMouseListener(new MouseAdapter() 
{
            @Override
            public void mouseClicked(MouseEvent e) 
{
                int row = tblTransactions.getSelectedRow();
                if (row != -1) {
                    txtTransactionID.setText(model.getValueAt(row, 0).toString());
                    txtBorrowerID.setText(model.getValueAt(row, 1).toString());
                    txtBookID.setText(model.getValueAt(row, 2).toString());

                    ((JTextField)borrowChooser.getDateEditor().getUiComponent()).setText(model.getValueAt(row, 3).toString());
                    ((JTextField)returnChooser.getDateEditor().getUiComponent()).setText(model.getValueAt(row, 4).toString());
                }
            }
        });

        setTitle("Transaction Management");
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
            String transactionID = txtTransactionID.getText();
            String borrowerID = txtBorrowerID.getText();
            String bookID = txtBookID.getText();
            String dateBorrowed = ((JTextField)borrowChooser.getDateEditor().getUiComponent()).getText();
            String dateReturned = ((JTextField)returnChooser.getDateEditor().getUiComponent()).getText();

            TransactionRecord record = new TransactionRecord(transactionID, borrowerID, bookID, dateBorrowed, dateReturned);
            transactionList.add(record);

            model.addRow(new Object[]{transactionID, borrowerID, bookID, dateBorrowed, dateReturned});

            txtTransactionID.setText("");
            txtBorrowerID.setText("");
            txtBookID.setText("");
            borrowChooser.setDate(null);
            returnChooser.setDate(null);
        }
        else if (e.getSource() == btnUpdate) 
{
            int row = tblTransactions.getSelectedRow();
            if (row != -1) 
{
                TransactionRecord record = transactionList.get(row);
                record.setTransactionID(txtTransactionID.getText());
                record.setBorrowerID(txtBorrowerID.getText());
                record.setBookID(txtBookID.getText());
                record.setDateBorrowed(((JTextField)borrowChooser.getDateEditor().getUiComponent()).getText());
                record.setDateReturned(((JTextField)returnChooser.getDateEditor().getUiComponent()).getText());

                model.setValueAt(record.getTransactionID(), row, 0);
                model.setValueAt(record.getBorrowerID(), row, 1);
                model.setValueAt(record.getBookID(), row, 2);
                model.setValueAt(record.getDateBorrowed(), row, 3);
                model.setValueAt(record.getDateReturned(), row, 4);
            }
        }
        else if (e.getSource() == btnDelete) 
{
            int row = tblTransactions.getSelectedRow();
            if (row != -1) 
{
                transactionList.remove(row);
                model.removeRow(row);
            }
        }
        else if (e.getSource() == btnView) 
{
            JOptionPane.showMessageDialog(this, "Total Transactions: " + transactionList.size());
        }
    }

    public static void main(String[] args) 
{
        new frmTransaction();
    }
}
