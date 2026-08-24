package view.panels;

import controller.OrderController;
import model.Order;
import view.MainFrame;

public class PreparingOrdersPanel extends OrderStatusPanel {

    public PreparingOrdersPanel(
            MainFrame mainFrame,
            OrderController orderController) {

        super(
                mainFrame,
                orderController,
                Order.PREPARING,
                "Preparing Orders"
        );
    }
}