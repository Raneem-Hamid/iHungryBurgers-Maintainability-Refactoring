package view.panels;

import controller.OrderController;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableModel;
import utils.KeyBindUtils;
import view.MainFrame;

public class OrderStatusPanel extends JPanel {

    private final MainFrame mainFrame;
    private final OrderController orderController;
    private final int status;

    private JTable table;
    private JButton btnBack;

    public OrderStatusPanel(
            MainFrame mainFrame,
            OrderController orderController,
            int status,
            String title) {

        this.mainFrame = mainFrame;
        this.orderController = orderController;
        this.status = status;

        initializeUI(title);

        addComponentListener(new java.awt.event.ComponentAdapter() {
            @Override
            public void componentShown(java.awt.event.ComponentEvent evt) {
                reloadTable();
            }
        });

        KeyBindUtils.bindKey(this, "ESCAPE", () -> btnBack.doClick());
    }

    private void initializeUI(String title) {

        setBackground(new Color(243, 243, 243));
        setPreferredSize(new Dimension(900, 650));
        setLayout(new BorderLayout());

        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(new Color(240, 154, 31));
        headerPanel.setPreferredSize(new Dimension(900, 95));

        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 36));
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);

        headerPanel.add(titleLabel, BorderLayout.CENTER);

        table = new JTable(createTableModel());
        table.setBackground(new Color(243, 243, 243));
        table.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        table.setForeground(Color.BLACK);

        JScrollPane scrollPane = new JScrollPane(table);

        btnBack = new JButton("Back");
        btnBack.setBackground(new Color(180, 31, 37));
        btnBack.setForeground(Color.WHITE);
        btnBack.setFont(new Font("Segoe UI", Font.PLAIN, 18));
        btnBack.setPreferredSize(new Dimension(100, 50));
        btnBack.setBorder(
                BorderFactory.createLineBorder(
                        new Color(0x27000c), 2, true
                )
        );

        btnBack.addActionListener(e ->
                mainFrame.showCard("VIEW_ORDERS")
        );

        JPanel bottomPanel = new JPanel();
        bottomPanel.setBackground(new Color(243, 243, 243));
        bottomPanel.add(btnBack);

        add(headerPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        add(bottomPanel, BorderLayout.SOUTH);
    }

    private DefaultTableModel createTableModel() {

        return new DefaultTableModel(
                new Object[][]{},
                new String[]{
                    "Order Id",
                    "Customer Id",
                    "Name",
                    "Order QTY",
                    "Total"
                }
        ) {
            private final Class<?>[] types = new Class<?>[]{
                String.class,
                String.class,
                String.class,
                Integer.class,
                Double.class
            };

            @Override
            public Class<?> getColumnClass(int columnIndex) {
                return types[columnIndex];
            }

            @Override
            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return false;
            }
        };
    }

    private void reloadTable() {

        DefaultTableModel model =
                (DefaultTableModel) table.getModel();

        model.setRowCount(0);

        orderController.getOrdersByStatus(status).forEach(order -> {

            model.addRow(new Object[]{
                order.getOrderID(),
                order.getCustomerID(),
                order.getCustomerName(),
                order.getQuantity(),
                order.getTotalPrice()
            });

            return true;
        });
    }
}