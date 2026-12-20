package delivery.repository;

import delivery.model.DeliveryReceipt;
import delivery.model.DeliveryType;
import org.apache.commons.csv.*;

import java.io.*;
import java.nio.file.*;
import java.util.ArrayList;


public class OrderRepository {

    private final Path path = Path.of("orders.csv");

    public void saveOrders(ArrayList<DeliveryReceipt> deliveries) throws IOException {
        Path temporaryPath = Path.of("orders.tmp");

        try (BufferedWriter writer = Files.newBufferedWriter(temporaryPath);
             CSVPrinter printer = new CSVPrinter(writer, CSVFormat.DEFAULT)) {

            printer.printRecord("orderNumber", "type", "description", "price");

            for (DeliveryReceipt delivery : deliveries) {
                printer.printRecord(
                        delivery.orderNumber(),
                        delivery.type().name(),
                        delivery.description(),
                        delivery.price()
                );
            }
        }

        Files.move(temporaryPath, path, StandardCopyOption.REPLACE_EXISTING);
    }

    public ArrayList<DeliveryReceipt> loadOrders() throws IOException {
        ArrayList<DeliveryReceipt> deliveries = new ArrayList<>();

        if (!Files.exists(path)) {
            return deliveries;
        }

        CSVFormat format = CSVFormat.DEFAULT.builder()
                .setHeader()
                .setSkipHeaderRecord(true)
                .get();

        try (BufferedReader reader = Files.newBufferedReader(path);
             CSVParser parser = format.parse(reader)) {

            for (CSVRecord row : parser.getRecords()) {
                int orderNumber = Integer.parseInt(row.get("orderNumber"));
                DeliveryType type = DeliveryType.valueOf(row.get("type"));
                String description = row.get("description");
                double price = Double.parseDouble(row.get("price"));

                DeliveryReceipt receipt = new DeliveryReceipt(
                        orderNumber, type, description, price
                );

                deliveries.add(receipt);
            }
        } catch (IllegalArgumentException e) {
            throw new IOException("Некорректные данные в файле заказов.", e);
        }

        return deliveries;
    }
}