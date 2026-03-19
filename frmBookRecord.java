import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import javax.swing.table.DefaultTableModel;

public class frmBookRecord extends JFrame implements ActionListener 
{
    public static ArrayList<BookRecord> bookList = new ArrayList<>();
    public static DefaultTableModel model = new DefaultTableModel(new String[]{"Title", "Author", "ISBN"}, 0);
    JTextField t1, t2, t3;
    JButton btnAdd, btnExit;

    public frmBookRecord() 
{
        setTitle("Manage Books");
        setSize(700, 500);
        setLayout(new BorderLayout());
        setLocationRelativeTo(null);

        JPanel p = new JPanel(new GridLayout(5, 2, 10, 10));
        p.setBackground(new Color(245, 245, 220));
        p.setBorder(BorderFactory.createTitledBorder("Book Entry"));

        p.add(new JLabel("Book Title:")); t1 = new JTextField(); p.add(t1);
        p.add(new JLabel("Author:")); t2 = new JTextField(); p.add(t2);
        p.add(new JLabel("ISBN:")); t3 = new JTextField(); p.add(t3);
        
        btnAdd = new JButton("ADD TO SHELF"); 
        btnAdd.setBackground(new Color(139, 69, 19)); 
        btnAdd.setForeground(Color.WHITE);
        btnAdd.addActionListener(this); 
        p.add(btnAdd);

        btnExit = new JButton("CLOSE");
        btnExit.addActionListener(e -> this.dispose());
        p.add(btnExit);

        JTable table = new JTable(model);
        add(p, BorderLayout.NORTH);
        add(new JScrollPane(table), BorderLayout.CENTER);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) 
{
        if (!t1.getText().isEmpty()) {
            BookRecord br = new BookRecord(t1.getText(), t2.getText(), 2026, "Gen", t3.getText());
            bookList.add(br);
            model.addRow(new Object[]{br.getTitle(), br.getAuthor(), br.getIsbn()});
            t1.setText(""); t2.setText(""); t3.setText("");
        }
    }
}