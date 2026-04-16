package com.smartorder;

import com.smartorder.model.Cliente;
import com.smartorder.model.Pedido;
import com.smartorder.model.Producto;
import com.smartorder.payment.MetodoPago;
import com.smartorder.payment.PagoEfectivo;
import com.smartorder.payment.PagoTarjeta;
import com.smartorder.report.ReporteVentas;
import com.smartorder.service.ClienteService;
import com.smartorder.service.PagoService;
import com.smartorder.service.PedidoService;
import com.smartorder.service.ProductoService;
import com.smartorder.util.MonedaUtil;

import java.math.BigDecimal;
import java.util.List;
import java.util.Scanner;

public class Main {
    private final Scanner scanner;
    private final ReporteVentas reporteVentas;
    private final ClienteService clienteService;
    private final ProductoService productoService;
    private final PedidoService pedidoService;
    private final PagoService pagoService;

    public Main() {
        this.scanner = new Scanner(System.in);
        this.reporteVentas = new ReporteVentas();
        this.clienteService = new ClienteService();
        this.productoService = new ProductoService();
        this.pedidoService = new PedidoService(reporteVentas);
        this.pagoService = new PagoService(reporteVentas);
    }

    public static void main(String[] args) {
        new Main().iniciar();
    }

    private void iniciar() {
        System.out.println("===================================");
        System.out.println("  SmartOrder - Sistema de Pedidos");
        System.out.println("===================================");

        boolean continuar = true;
        while (continuar) {
            mostrarMenuPrincipal();
            int opcion = leerEntero("Selecciona una opción: ");

            switch (opcion) {
                case 1 -> registrarCliente();
                case 2 -> consultarClientes();
                case 3 -> registrarProducto();
                case 4 -> consultarProductos();
                case 5 -> crearPedido();
                case 6 -> agregarProductoAPedido();
                case 7 -> eliminarProductoDePedido();
                case 8 -> consultarPedidos();
                case 9 -> procesarPago();
                case 10 -> mostrarReporteVentas();
                case 0 -> {
                    continuar = false;
                    System.out.println("Saliendo del sistema. ¡Hasta luego!");
                }
                default -> System.out.println("Opción inválida. Intenta nuevamente.");
            }
        }
    }

    private void mostrarMenuPrincipal() {
        System.out.println("\n========= MENÚ PRINCIPAL =========");
        System.out.println("1. Registrar cliente");
        System.out.println("2. Consultar clientes registrados");
        System.out.println("3. Registrar producto");
        System.out.println("4. Consultar productos");
        System.out.println("5. Crear pedido");
        System.out.println("6. Agregar producto a pedido");
        System.out.println("7. Eliminar producto de pedido");
        System.out.println("8. Consultar pedidos");
        System.out.println("9. Procesar pago");
        System.out.println("10. Ver reporte de ventas");
        System.out.println("0. Salir");
    }

    private void registrarCliente() {
        try {
            System.out.println("\n--- Registrar cliente ---");
            String nombre = leerTextoNoVacio("Nombre: ");
            String telefono = leerTextoNoVacio("Teléfono: ");
            String direccion = leerTextoNoVacio("Dirección: ");
            Cliente cliente = clienteService.registrarCliente(nombre, telefono, direccion);
            System.out.println("Cliente registrado con éxito. ID: " + cliente.getId());
        } catch (Exception ex) {
            System.out.println("Error al registrar cliente: " + ex.getMessage());
        }
    }

    private void consultarClientes() {
        System.out.println("\n--- Clientes registrados ---");
        List<Cliente> clientes = clienteService.consultarClientesRegistrados();
        if (clientes.isEmpty()) {
            System.out.println("No hay clientes registrados.");
            return;
        }

        clientes.forEach(cliente -> System.out.println(
                "ID: " + cliente.getId()
                        + " | Nombre: " + cliente.getNombre()
                        + " | Teléfono: " + cliente.getTelefono()
                        + " | Dirección: " + cliente.getDireccion()
        ));
    }

    private void registrarProducto() {
        try {
            System.out.println("\n--- Registrar producto ---");
            String nombre = leerTextoNoVacio("Nombre: ");
            BigDecimal precio = leerBigDecimalPositivo("Precio: ");
            boolean disponible = leerSiNo("¿Disponible? (s/n): ");
            Producto producto = productoService.registrarProducto(nombre, precio, disponible);
            System.out.println("Producto registrado con éxito. ID: " + producto.getId());
        } catch (Exception ex) {
            System.out.println("Error al registrar producto: " + ex.getMessage());
        }
    }

    private void consultarProductos() {
        System.out.println("\n--- Productos ---");
        List<Producto> productos = productoService.consultarProductos();
        if (productos.isEmpty()) {
            System.out.println("No hay productos registrados.");
            return;
        }

        productos.forEach(producto -> System.out.println(
                "ID: " + producto.getId()
                        + " | Nombre: " + producto.getNombre()
                        + " | Precio: " + MonedaUtil.formatearMoneda(producto.getPrecio())
                        + " | Disponible: " + (producto.isDisponible() ? "Sí" : "No")
        ));
    }

    private void crearPedido() {
        try {
            System.out.println("\n--- Crear pedido ---");
            List<Cliente> clientes = clienteService.consultarClientesRegistrados();
            if (clientes.isEmpty()) {
                System.out.println("Debes registrar al menos un cliente antes de crear pedidos.");
                return;
            }

            consultarClientes();
            String clienteId = leerTextoNoVacio("Ingresa el ID del cliente: ");
            Cliente cliente = clienteService.obtenerClientePorId(clienteId);
            Pedido pedido = pedidoService.crearPedido(cliente);
            System.out.println("Pedido creado con éxito. ID: " + pedido.getId());
        } catch (Exception ex) {
            System.out.println("Error al crear pedido: " + ex.getMessage());
        }
    }

    private void agregarProductoAPedido() {
        try {
            System.out.println("\n--- Agregar producto a pedido ---");
            if (pedidoService.consultarPedidos().isEmpty()) {
                System.out.println("No hay pedidos creados.");
                return;
            }
            if (productoService.consultarProductos().isEmpty()) {
                System.out.println("No hay productos registrados.");
                return;
            }

            consultarPedidos();
            String pedidoId = leerTextoNoVacio("Ingresa el ID del pedido: ");
            consultarProductos();
            String productoId = leerTextoNoVacio("Ingresa el ID del producto: ");

            Producto producto = productoService.obtenerProductoPorId(productoId);
            pedidoService.agregarProducto(pedidoId, producto);
            System.out.println("Producto agregado correctamente al pedido " + pedidoId + ".");
        } catch (Exception ex) {
            System.out.println("Error al agregar producto: " + ex.getMessage());
        }
    }

    private void eliminarProductoDePedido() {
        try {
            System.out.println("\n--- Eliminar producto de pedido ---");
            if (pedidoService.consultarPedidos().isEmpty()) {
                System.out.println("No hay pedidos creados.");
                return;
            }

            consultarPedidos();
            String pedidoId = leerTextoNoVacio("Ingresa el ID del pedido: ");
            Pedido pedido = pedidoService.obtenerPedidoPorId(pedidoId);
            if (pedido.getProductos().isEmpty()) {
                System.out.println("Ese pedido no tiene productos.");
                return;
            }

            System.out.println("Productos del pedido:");
            pedido.getProductos().forEach(producto -> System.out.println(
                    "ID: " + producto.getId()
                            + " | Nombre: " + producto.getNombre()
                            + " | Precio: " + MonedaUtil.formatearMoneda(producto.getPrecio())
            ));

            String productoId = leerTextoNoVacio("Ingresa el ID del producto a eliminar: ");
            boolean eliminado = pedidoService.eliminarProducto(pedidoId, productoId);
            if (eliminado) {
                System.out.println("Producto eliminado del pedido.");
            } else {
                System.out.println("No se encontró un producto con ese ID en el pedido.");
            }
        } catch (Exception ex) {
            System.out.println("Error al eliminar producto: " + ex.getMessage());
        }
    }

    private void consultarPedidos() {
        System.out.println("\n--- Pedidos ---");
        List<Pedido> pedidos = pedidoService.consultarPedidos();
        if (pedidos.isEmpty()) {
            System.out.println("No hay pedidos registrados.");
            return;
        }

        for (Pedido pedido : pedidos) {
            System.out.println("ID Pedido: " + pedido.getId()
                    + " | Cliente: " + pedido.getCliente().getNombre()
                    + " | Cantidad productos: " + pedido.getProductos().size()
                    + " | Total: " + MonedaUtil.formatearMoneda(pedido.getTotal())
                    + " | Pagado: " + (pagoService.estaPagado(pedido.getId()) ? "Sí" : "No"));
            if (!pedido.getProductos().isEmpty()) {
                System.out.println("  Productos:");
                pedido.getProductos().forEach(producto -> System.out.println(
                        "  - " + producto.getNombre() + " (" + MonedaUtil.formatearMoneda(producto.getPrecio()) + ")"
                ));
            }
        }
    }

    private void procesarPago() {
        try {
            System.out.println("\n--- Procesar pago ---");
            if (pedidoService.consultarPedidos().isEmpty()) {
                System.out.println("No hay pedidos registrados.");
                return;
            }

            consultarPedidos();
            String pedidoId = leerTextoNoVacio("Ingresa el ID del pedido a pagar: ");
            Pedido pedido = pedidoService.obtenerPedidoPorId(pedidoId);

            System.out.println("Métodos de pago:");
            System.out.println("1. Efectivo");
            System.out.println("2. Tarjeta");
            int opcionPago = leerEntero("Selecciona método de pago: ");
            MetodoPago metodoPago = crearMetodoPago(opcionPago);

            pagoService.procesarPago(pedido, metodoPago);
            System.out.println("Pago procesado con éxito por "
                    + metodoPago.getNombreMetodo()
                    + ". Total pagado: "
                    + MonedaUtil.formatearMoneda(pedido.getTotal()));
        } catch (Exception ex) {
            System.out.println("Error al procesar pago: " + ex.getMessage());
        }
    }

    private MetodoPago crearMetodoPago(int opcionPago) {
        return switch (opcionPago) {
            case 1 -> new PagoEfectivo();
            case 2 -> {
                String numeroTarjeta = leerTextoNoVacio("Número de tarjeta: ");
                String titular = leerTextoNoVacio("Titular de la tarjeta: ");
                yield new PagoTarjeta(numeroTarjeta, titular);
            }
            default -> throw new IllegalArgumentException("Opción de pago inválida");
        };
    }

    private void mostrarReporteVentas() {
        System.out.println("\n--- Reporte de ventas ---");
        System.out.println("Cantidad de pedidos realizados: " + reporteVentas.getCantidadPedidosRealizados());
        System.out.println("Total de ventas: " + MonedaUtil.formatearMoneda(reporteVentas.getTotalVentas()));
    }

    private int leerEntero(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String entrada = scanner.nextLine().trim();
            try {
                return Integer.parseInt(entrada);
            } catch (NumberFormatException ex) {
                System.out.println("Debes ingresar un número entero.");
            }
        }
    }

    private BigDecimal leerBigDecimalPositivo(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String entrada = scanner.nextLine().trim().replace(",", ".");
            try {
                BigDecimal valor = new BigDecimal(entrada);
                if (valor.compareTo(BigDecimal.ZERO) <= 0) {
                    System.out.println("El valor debe ser mayor que cero.");
                    continue;
                }
                return valor;
            } catch (NumberFormatException ex) {
                System.out.println("Debes ingresar un número válido.");
            }
        }
    }

    private String leerTextoNoVacio(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String texto = scanner.nextLine().trim();
            if (!texto.isEmpty()) {
                return texto;
            }
            System.out.println("El valor no puede estar vacío.");
        }
    }

    private boolean leerSiNo(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String entrada = scanner.nextLine().trim().toLowerCase();
            if (entrada.equals("s") || entrada.equals("si")) {
                return true;
            }
            if (entrada.equals("n") || entrada.equals("no")) {
                return false;
            }
            System.out.println("Respuesta inválida. Escribe 's' o 'n'.");
        }
    }
}
