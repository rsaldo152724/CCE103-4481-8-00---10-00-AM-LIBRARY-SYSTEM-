import javax.swing.*;
import java.awt.event.*;
import javax.swing.event.*;

public class PrjLibrarySystem extends JFrame implements ActionListener, MenuListener 
{
    JMenuBar menuBar;
    JMenu mnuRecords, mnuTransactions, mnuExit;
    JMenuItem itemBooks, itemBorrowers, itemTransactions;

    public PrjLibrarySystem() 
{
        menuBar = new JMenuBar();
        mnuRecords = new JMenu("Records");
        mnuTransactions = new JMenu("Transactions");
        mnuExit = new JMenu("Exit");

        itemBooks = new JMenuItem("Books");
        itemBorrowers = new JMenuItem("Borrowers");
        itemTransactions = new JMenuItem("Transactions");

        setJMenuBar(menuBar);
        menuBar.add(mnuRecords);
        menuBar.add(mnuTransactions);
        menuBar.add(mnuExit);

        mnuRecords.add(itemBooks);
        mnuRecords.add(itemBorrowers);
        mnuTransactions.add(itemTransactions);

        mnuExit.addMenuListener(this);
        itemBooks.addActionListener(this);
        itemBorrowers.addActionListener(this);
        itemTransactions.addActionListener(this);

        setTitle("Library Management System");
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent evt) 
{
        if(evt.getSource().equals(itemBooks)) 
{
            frmLibrary lib = new frmLibrary();
            lib.setTitle("Book Entry");
            lib.setBounds(300,200,700,400);
            lib.setVisible(true);
        }
        else if(evt.getSource().equals(itemBorrowers)) 
{
            frmBorrower bor = new frmBorrower();
            bor.setTitle("Borrower Entry");
            bor.setBounds(300,200,700,400);
            bor.setVisible(true);
        }
        else if(evt.getSource().equals(itemTransactions)) 
{
            frmTransaction trans = new frmTransaction();
            trans.setTitle("Transaction Entry");
            trans.setBounds(300,200,800,400);
            trans.setVisible(true);
        }
    }

    @Override
    public void menuSelected(MenuEvent evt) 
{
        if(evt.getSource().equals(mnuExit)) 
{
            JOptionPane.showMessageDialog(this, "Exiting Library System...");
            System.exit(0);
        }
    }
    @Override
    public void menuDeselected(MenuEvent evt) {}
    @Override
    public void menuCanceled(MenuEvent evt) {}

    public static void main(String[] args) {
        new PrjLibrarySystem();
    }
}
