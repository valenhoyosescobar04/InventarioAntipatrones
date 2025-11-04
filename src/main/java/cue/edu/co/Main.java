package cue.edu.co;

import cue.edu.co.model.Product;
import cue.edu.co.repository.ProductRepository;
import cue.edu.co.repository.OrderRepository;
import cue.edu.co.service.*;
import cue.edu.co.exception.*;

import java.util.Scanner;
import java.util.logging.Level;
import java.util.logging.Logger;

public class Main {


    private static final Logger logger = Logger.getLogger(Main.class.getName());

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ProductRepository productRepo = new ProductRepository();
        OrderRepository orderRepo = new OrderRepository();
        InventoryService inventoryService = new InventoryService(productRepo);
        NotificationService notificationService = new EmailService();
        OrderService orderService = new OrderService(orderRepo, inventoryService, notificationService);

        logger.info("🚀 Sistema de Gestión de Inventario iniciado.");

        boolean continuar = true;

        while (continuar) {
            logger.info("""
                    \n===== MENÚ PRINCIPAL =====
                    1. Agregar producto
                    2. Mostrar inventario
                    3. Crear pedido
                    4. Salir
                    Seleccione una opción:
                    """);

            int opcion;
            try {
                opcion = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                logger.warning("Entrada no válida. Ingrese un número del 1 al 4.");
                continue;
            }

            switch (opcion) {
                case 1 -> {
                    try {
                        logger.info("Ingrese los datos del producto:");

                        logger.info("➡ ID del producto:");
                        String id = sc.nextLine();

                        logger.info("➡ Nombre del producto:");
                        String name = sc.nextLine();

                        logger.info("➡ Cantidad inicial:");
                        int qty = Integer.parseInt(sc.nextLine());

                        Product p = new Product(id, name, qty);
                        inventoryService.addProduct(p);
                        logger.info("Producto agregado correctamente.");

                    } catch (NumberFormatException e) {
                        logger.warning("Cantidad inválida. Intente de nuevo.");
                    } catch (Exception e) {
                        logger.log(Level.SEVERE, " Error al agregar producto: " + e.getMessage(), e);
                    }
                }

                case 2 -> {
                    logger.info("📦 Inventario actual:");
                    if (inventoryService.listAll().isEmpty()) {
                        logger.info("No hay productos registrados.");
                    } else {
                        inventoryService.listAll().forEach(prod ->
                                logger.info("🧾 " + prod.getId() + " - " + prod.getName() +
                                        " - Cantidad: " + prod.getQuantity())
                        );
                    }
                }

                case 3 -> {
                    try {
                        logger.info("🛒 Crear nuevo pedido:");

                        logger.info("➡ ID del producto:");
                        String pid = sc.nextLine();

                        logger.info("➡ Cantidad a comprar:");
                        int cantidad = Integer.parseInt(sc.nextLine());

                        logger.info("➡ Correo del cliente:");
                        String correo = sc.nextLine();

                        orderService.createOrder(pid, cantidad, correo);
                        logger.info(" Pedido creado correctamente.");

                    } catch (ProductNotFoundException | InsufficientStockException e) {
                        logger.warning("⚠️ " + e.getMessage());
                    } catch (NumberFormatException e) {
                        logger.warning("⚠️ Cantidad inválida. Intente de nuevo.");
                    } catch (Exception e) {
                        logger.log(Level.SEVERE, " Error inesperado: " + e.getMessage(), e);
                    }
                }

                case 4 -> {
                    continuar = false;
                    logger.info("Cerrando sistema...");
                }

                default -> logger.warning(" Opción no válida. Intente nuevamente.");
            }
        }

        sc.close();
        logger.info("✅ Programa finalizado correctamente.");
    }
}
