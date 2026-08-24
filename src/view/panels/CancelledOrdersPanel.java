package view.panels;

import controller.OrderController;
import model.Order;
import view.MainFrame;

public class CancelledOrdersPanel extends OrderStatusPanel {

    public CancelledOrdersPanel(
            MainFrame mainFrame,
            OrderController orderController) {

        super(
                mainFrame,
                orderController,
                Order.CANCELLED,
                "Cancelled Orders"
        );
    }
}