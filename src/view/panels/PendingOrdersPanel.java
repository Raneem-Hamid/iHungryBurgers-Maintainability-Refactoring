package view.panels;

import controller.OrderController;
import model.Order;
import view.MainFrame;

public class PendingOrdersPanel extends OrderStatusPanel {

    public PendingOrdersPanel(
            MainFrame mainFrame,
            OrderController orderController) {

        super(
                mainFrame,
                orderController,
                Order.PENDING,
                "Pending Orders"
        );
    }
}