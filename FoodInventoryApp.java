import java.awt.*;
import java.util.ArrayList;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class FoodInventoryApp extends JFrame {

    private final ArrayList<FoodItem> pantry = new ArrayList<>();
    private final DefaultTableModel model;
    private final JLabel totalLabel = new JLabel();

    public FoodInventoryApp() {

        setTitle("Food Bank Inventory Tracker");
        setSize(750, 450);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JLabel title = new JLabel("FOOD BANK INVENTORY TRACKER ", JLabel.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 24));
        title.setForeground(new Color(0, 102, 51));
        title.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        add(title, BorderLayout.NORTH);

        model = new DefaultTableModel(new String[]{"Item Name", "Days Left", "Status"}, 0);

        JTable table = new JTable(model);
        table.setRowHeight(30);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 15));
        table.getTableHeader().setBackground(new Color(34, 139, 34));
        table.getTableHeader().setForeground(Color.WHITE);
        table.setSelectionBackground(new Color(144, 238, 144));
        table.setGridColor(Color.LIGHT_GRAY);
        add(new JScrollPane(table), BorderLayout.CENTER);

        JButton add = new JButton("Add New Item");
        JButton urgent = new JButton("⚠ Show Urgent");
        JButton all = new JButton(" Show All");
        JButton exit = new JButton("Exit");

        Font f = new Font("Segoe UI", Font.BOLD, 13);

        for (JButton b : new JButton[]{add, urgent, all, exit}) {
            b.setFont(f);
            b.setForeground(Color.WHITE);
        }

        add.setBackground(new Color(46,125,50));
        urgent.setBackground(new Color(255,152,0));
        all.setBackground(new Color(25,118,210));
        exit.setBackground(new Color(198,40,40));

        JPanel panel = new JPanel();
        panel.add(add);
        panel.add(urgent);
        panel.add(all);
        panel.add(exit);

        totalLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));

        JPanel south = new JPanel(new BorderLayout());
        south.add(totalLabel, BorderLayout.WEST);
        south.add(panel, BorderLayout.EAST);
        add(south, BorderLayout.SOUTH);

        pantry.add(new FoodItem("Fresh Milk",3));
        pantry.add(new FoodItem("Canned Soup",180));
        pantry.add(new FoodItem("Whole Wheat Bread",6));

        refreshTable();

        JOptionPane.showMessageDialog(this,
                "Welcome to the Food Bank Inventory System!",
                "Welcome",
                JOptionPane.INFORMATION_MESSAGE);

        add.addActionListener(e -> {
            String name = JOptionPane.showInputDialog(this,"Enter Item Name:");
            if(name==null || name.trim().isEmpty())
                return;

            try{
                int days = Integer.parseInt(JOptionPane.showInputDialog(this,"Days Until Expiration:"));
                pantry.add(new FoodItem(name,days));
                refreshTable();
                JOptionPane.showMessageDialog(this," Item Added Successfully!");
            }catch(Exception ex){
                JOptionPane.showMessageDialog(this,"Enter a valid number.");
            }
        });

        urgent.addActionListener(e -> {
            model.setRowCount(0);
            for(FoodItem item:pantry)
                if(item.getDaysUntilExpiration()<=7)
                    model.addRow(new Object[]{item.getName(),item.getDaysUntilExpiration(),item.getStatus()});
        });

        all.addActionListener(e -> refreshTable());

        exit.addActionListener(e -> {
            if(JOptionPane.showConfirmDialog(this,"Exit Application?","Confirm",
                    JOptionPane.YES_NO_OPTION)==JOptionPane.YES_OPTION)
                System.exit(0);
        });

        setVisible(true);
    }

    private void refreshTable() {
        model.setRowCount(0);
        int urgent = 0;
        for(FoodItem item:pantry){
            if(item.getDaysUntilExpiration()<=7) urgent++;
            model.addRow(new Object[]{
                    item.getName(),
                    item.getDaysUntilExpiration(),
                    item.getStatus()
            });
        }
        totalLabel.setText("Total Items: " + pantry.size() + "    |    Urgent Items: " + urgent);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(FoodInventoryApp::new);
    }
}