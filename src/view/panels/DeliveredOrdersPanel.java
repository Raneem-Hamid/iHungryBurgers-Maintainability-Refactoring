package view.panels;

import controller.OrderController;
import model.Order;
import view.MainFrame;

public class DeliveredOrdersPanel extends OrderStatusPanel {

    public DeliveredOrdersPanel(
            MainFrame mainFrame,
            OrderController orderController) {

        super(
                mainFrame,
                orderController,
                Order.DELIVERED,
                "Delivered Orders"
        );
    }
}