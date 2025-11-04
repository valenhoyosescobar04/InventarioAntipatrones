package cue.edu.co.service;


import cue.edu.co.model.Order;

import java.util.logging.Logger;

public class EmailService implements NotificationService {

    // crea el logger asociado a la clase
    private static final Logger logger = Logger.getLogger(EmailService.class.getName());

    @Override
    public void notifyOrderCreated(String email, Order order) {
        String body = String.format(
                "Pedido %s confirmado. Producto: %s | Cantidad: %d",
                order.getId(), order.getProductId(), order.getQuantity()
        );

        logger.info("Enviando correo a: " + email);
        logger.fine("Contenido del correo: " + body); // fine = nivel detallado (debug)
    }
}
