package main;

import java.util.ArrayList;
import java.util.Arrays;
import model.Product;
import model.Sale;
import model.Amount;
import java.util.Scanner;
import model.Client;
import model.Employee;

public class Shop {

    static Scanner scanner = new Scanner(System.in);

    private double cash = 100.00;
    private static ArrayList<Product> inventory;
    private int numberProducts;
    private static ArrayList<Sale> sales;
    private static int countSales;
    private static int totalSales;

    final static double TAX_RATE = 1.04;

    public static void main(String[] args) {

        inventory = new ArrayList<>();
        sales = new ArrayList<>();
        Shop shop = new Shop();

        boolean log;

        do {
            log = shop.initSession();
            if (!log) {
                System.out.println("Id o contrasenya incorrectos! ");
            } else {
                System.out.println("Iniciando sesion...!");
            }
        } while (!log);

        shop.loadInventory();

        int opcion;
        boolean exit = false;

        do {
            System.out.println("\n");
            System.out.println("===========================");
            System.out.println("Menu principal miTienda.com");
            System.out.println("===========================");
            System.out.println("1) Contar caja");
            System.out.println("2) A\u00f1adir producto");
            System.out.println("3) A\u00f1adir stock");
            System.out.println("4) Marcar producto proxima caducidad");
            System.out.println("5) Ver inventario");
            System.out.println("6) Venta");
            System.out.println("7) Ver ventas");
            System.out.println("8) Total Ventas");
            System.out.println("9) Eliminar Producto");
            System.out.println("10) Exit");
            System.out.print("Seleccione una opcion: ");
            opcion = scanner.nextInt();

            switch (opcion) {
                case 1:
                    shop.showCash();
                    break;

                case 2:
                    shop.addProduct();
                    break;

                case 3:
                    shop.addStock();
                    break;

                case 4:
                    shop.setExpired();
                    break;

                case 5:
                    shop.showInventory();
                    break;

                case 6:
                    shop.sale();
                    break;

                case 7:
                    shop.showSales();
                    break;

                case 8:
                    shop.totalSales();
                    break;

                case 9:
                    shop.eraseProduct();
                    break;
                case 10:
                    exit = true;
                    break;
            }
        } while (!exit);
    }

    /**
     * load initial inventory to shop
     */
    public void loadInventory() {
        inventory = new ArrayList<>();

        inventory.add(new Product("Manzana", new Amount(10.00), true, 10));
        inventory.add(new Product("Pera", new Amount(20.00), true, 20));
        inventory.add(new Product("Hamburguesa", new Amount(30.00), true, 30));
        inventory.add(new Product("Fresa", new Amount(5.00), true, 20));
    }

    /**
     * log in
     */
    public boolean initSession() {
        System.out.println("Introduzca id de empleado: ");
        int numero = scanner.nextInt();

        System.out.println("Introduzca nombre de empleado: ");
        scanner.nextLine();
        String name = scanner.nextLine();

        System.out.println("Introduzca contraseña");
        String password = scanner.nextLine();

        Employee e = new Employee(numero, password, name);

        boolean logIn = e.login(numero, password);

        return logIn;
    }

    /**
     * show current total cash
     */
    public void showCash() {
        System.out.println("Dinero actual: " + cash);
    }

    /**
     * add a new product to inventory getting data from console
     */
    public void addProduct() {

        System.out.print("Nombre: ");
        scanner.nextLine();
        String name = scanner.nextLine();

        Product product = findProduct(name);

        if (product == null) {
            System.out.print("Precio mayorista: ");
            double wholesalerPrice = scanner.nextDouble();
            System.out.print("Stock: ");
            int stock = scanner.nextInt();
            inventory.add(new Product(name, new Amount(wholesalerPrice), true, stock));
        }
        if (product != null) {
            System.out.println("Producto ya existe!");
        }
    }

    /**
     * add stock for a specific product
     */
    public void addStock() {
        scanner = new Scanner(System.in);
        System.out.print("Seleccione un nombre de producto: ");
        String name = scanner.next();
        Product product = findProduct(name);

        if (product != null) {
            // ask for stock
            System.out.print("Seleccione la cantidad a a\u00f1adir: ");
            int stock = scanner.nextInt();
            // update stock product
            product.setStock(product.getStock() + stock);
            System.out.println("El stock del producto " + name + " ha sido actualizado a " + product.getStock());

        } else {
            System.out.println("No se ha encontrado el producto con nombre " + name);
        }
    }

    /**
     * set a product as expired
     */
    public void setExpired() {
        scanner = new Scanner(System.in);
        System.out.print("Seleccione un nombre de producto: ");
        String name = scanner.next();

        Product product = findProduct(name);
        if (product != null) {
            Amount expire = product.expire(product.getPublicPrice());
            product.setPublicPrice(expire);
            System.out.println("El precio del producto " + name + " ha sido actualizado a " + product.getPublicPrice());
        } else {
            System.out.println("El producto no existe!");
        }
    }

    /**
     * show all inventory
     */
    public void showInventory() {
        System.out.println("Contenido actual de la tienda:");
        for (Product product : inventory) {
            if (product != null) {
                System.out.println(product.getName() + " - " + product.getStock());
            }
        }
    }

    /**
     * make a sale of products to a client
     */
    public void sale() {
        // ask for client name
        scanner = new Scanner(System.in);
        System.out.println("Realizar venta, escribir nombre cliente");
        String client = scanner.nextLine();

        System.out.println("Introduzca id de cliente");
        int id = scanner.nextInt();
        scanner.nextLine();

        // sale product until input name is not 0
        String name = "";
        /**
         * Crear arrayList carrito
         */
        ArrayList<Product> carrito = new ArrayList<>();

        Amount totalAmount = new Amount(0.00);
        Client cl = new Client(client);

        while (!name.equals("0")) {
            System.out.println("Introduce el nombre del producto, escribir 0 para terminar:");
            name = scanner.nextLine();

            if (name.equals("0")) {
                break;
            }

            Product product = findProduct(name);
            boolean productAvailable = false;

            if (product != null && product.isAvailable()) {
                productAvailable = true;
                // if no more stock, set as not available to sale
                if (product.getStock() == 0) {
                    product.setAvailable(false);
                }

                totalAmount.setValue(totalAmount.getValue() + product.getPublicPrice().getValue());
                product.setStock(product.getStock() - 1);

                System.out.println("Producto vendido con exito");
                //carrito[countSales] = product;

                carrito.add(product);
                countSales++;
            }

            if (!productAvailable) {
                System.out.println("Producto no encontrado o sin stock");
            }
        }
        // show cost total
        totalAmount.setValue(totalAmount.getValue() * TAX_RATE);
        /**
         * a�adir todo al sale de arriba (CLIENTE, PRODUCTO, AMOUNT)
         */

        //sales{0} = sale;
        boolean paid = cl.pay(totalAmount);

        //NUNCA ENTRA AL ELSE DE ABAJO Y EL GET BALANCE NUNCA CAMBIA
        cash += totalAmount.getValue();
        Sale sale = new Sale(cl, carrito, totalAmount);
        sales.add(sale);

        if (paid) {
            System.out.println("Venta realizada con exito, total: " + totalAmount);
            System.out.println("Dinero que le queda al cliente: " + cl.getBalance());
        } else {
            cash += totalAmount.getValue();
            System.out.println("Venta realizada con exito, total: " + totalAmount);
            System.out.println("El cliente debe: " + cl.getBalance());
        }
    }

    /**
     * show all sales
     */
    public void showSales() {
        scanner = new Scanner(System.in);

        System.out.println("Lista de ventas:");

        for (Sale sale : sales) {
            if (sale != null) {
                System.out.print(sale.getClient().getName().toUpperCase());

                ArrayList<Product> productos = sale.getProducts();

                for (Product p : productos) {
                    if (p != null) {
                        System.out.print(" " + p.getName());
                    }
                }
                System.out.print(" " + sale.getAmount() + "\n");
            } else {
                System.out.println("No ha entrado error!");
            }
        }
    }

    /**
     * Number of total sales
     */
    public void totalSales() {
        System.out.println("Numero de ventas: ");

        for (Sale sale : sales) {
            if (sale != null) {
                totalSales++;
            }
        }

        if (totalSales == 0) {
            System.out.println("No hay ventas disponibles");
        } else {
            System.out.println("El numero de ventas es " + totalSales);
        }
    }

    /**
     * Erase the product
     */
    public void eraseProduct() {
        System.out.println("Escriba el nombre del producto que desea eliminar: ");
        scanner.nextLine();

        String name = scanner.nextLine();
        Product prod = findProduct(name);
        if (prod == null) {
            System.out.println("Producto no encontrado");
            return;
        }
        inventory.remove(prod);
        System.out.println("Producto eliminado");
    }

    /**
     * find product by name
     *
     * @param name
     * @return product found by name
     */
    public Product findProduct(String name) {
        for (Product product : inventory) {
            if (product != null && product.getName().equalsIgnoreCase(name)) {
                return product;
            }

        }
        return null;
    }

}
