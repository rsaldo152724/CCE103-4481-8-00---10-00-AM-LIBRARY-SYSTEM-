import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import com.toedter.calendar.JDateChooser;

public class frmLibrary extends JFrame implements ActionListener 
{
    Container con;
    JLabel lblBanner, lblBookID, lblTitle, lblAuthor, lblISBN, lblGenre, lblYear;
    JTextField txtBookID, txtTitle, txtAuthor, txtISBN, txtGenre;
    JButton btnAdd, btnUpdate, btnDelete, btnView;
    JDateChooser dateChooser;
    JTable tblBooks;
    JScrollPane scrollPane;
    DefaultTableModel model;

    static ArrayList<BookRecord> bookList = new ArrayList<>();

    String[] header = {"Book ID", "Title", "Author", "Year", "ISBN", "Genre"};

    public frmLibrary() 
{
        con = getContentPane();
        con.setLayout(null);

        lblBanner = new JLabel("Library Management System", JLabel.CENTER);
        lblBanner.setFont(new Font("Serif", Font.BOLD, 20));
        lblBanner.setOpaque(true);
        lblBanner.setBackground(new Color(222, 184, 135));
        lblBanner.setBounds(20, 10, 1085, 30);
        con.add(lblBanner);

        lblBookID = new JLabel("Book ID:");
        lblBookID.setBounds(50, 60, 100, 30);
        con.add(lblBookID);

        txtBookID = new JTextField();
        txtBookID.setBounds(150, 60, 200, 30);
        con.add(txtBookID);

        lblTitle = new JLabel("Title:");
        lblTitle.setBounds(400, 60, 100, 30);
        con.add(lblTitle);

        txtTitle = new JTextField();
        txtTitle.setBounds(500, 60, 200, 30);
        con.add(txtTitle);

        lblAuthor = new JLabel("Author:");
        lblAuthor.setBounds(750, 60, 100, 30);
        con.add(lblAuthor);

        txtAuthor = new JTextField();
        txtAuthor.setBounds(850, 60, 200, 30);
        con.add(txtAuthor);

        lblISBN = new JLabel("ISBN:");
        lblISBN.setBounds(50, 100, 100, 30);
        con.add(lblISBN);

        txtISBN = new JTextField();
        txtISBN.setBounds(150, 100, 200, 30);
        con.add(txtISBN);

        lblGenre = new JLabel("Genre:");
        lblGenre.setBounds(400, 100, 100, 30);
        con.add(lblGenre);

        txtGenre = new JTextField();
        txtGenre.setBounds(500, 100, 200, 30);
        con.add(txtGenre);

        lblYear = new JLabel("Year:");
        lblYear.setBounds(750, 100, 100, 30);
        con.add(lblYear);

        dateChooser = new JDateChooser();
        dateChooser.setBounds(850, 100, 200, 30);
        con.add(dateChooser);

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
        tblBooks = new JTable(model);
        scrollPane = new JScrollPane(tblBooks);
        scrollPane.setBounds(50, 200, 1000, 300);
        con.add(scrollPane);

        for (BookRecord b : bookList) 
{
            model.addRow(new Object[]{b.bookID, b.title, b.author, b.year, b.isbn, b.genre});
        }

        setTitle("Library Management System");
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
            String bookID = txtBookID.getText();
            String title = txtTitle.getText();
            String author = txtAuthor.getText();
            String year = ((JTextField)dateChooser.getDateEditor().getUiComponent()).getText();
            String isbn = txtISBN.getText();
            String genre = txtGenre.getText();

            BookRecord record = new BookRecord(bookID, title, author, year, isbn, genre);
            bookList.add(record);

            model.addRow(new Object[]{bookID, title, author, year, isbn, genre});

            txtBookID.setText("");
            txtTitle.setText("");
            txtAuthor.setText("");
            txtISBN.setText("");
            txtGenre.setText("");
            dateChooser.setDate(null);
        }
        else if (e.getSource() == btnUpdate) 
{
            int row = tblBooks.getSelectedRow();
            if (row != -1) 
{
                BookRecord record = bookList.get(row);
                record.bookID = txtBookID.getText();
                record.title = txtTitle.getText();
                record.author = txtAuthor.getText();
                record.year = ((JTextField)dateChooser.getDateEditor().getUiComponent()).getText();
                record.isbn = txtISBN.getText();
                record.genre = txtGenre.getText();

                model.setValueAt(record.bookID, row, 0);
                model.setValueAt(record.title, row, 1);
                model.setValueAt(record.author, row, 2);
                model.setValueAt(record.year, row, 3);
                model.setValueAt(record.isbn, row, 4);
                model.setValueAt(record.genre, row, 5);
            }
        }
        else if (e.getSource() == btnDelete) 
{
            int row = tblBooks.getSelectedRow();
            if (row != -1) 
{
                bookList.remove(row);
                model.removeRow(row);
            }
        }
        else if (e.getSource() == btnView) {

            JOptionPane.showMessageDialog(this, "Total Books: " + bookList.size());
        }
    }

    public static void main(String[] args) 
{
        new frmLibrary();
    }
}

class BookRecord 
{
    String bookID, title, author, year, isbn, genre;

    public BookRecord(String bookID, String title, String author, String year, String isbn, String genre) 
{
        this.bookID = bookID;
        this.title = title;
        this.author = author;
        this.year = year;
        this.isbn = isbn;
        this.genre = genre;
    }
}