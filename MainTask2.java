import java.util.*;

record Order(String id, String type, int quantity) {}

class ShoeWarehouse {
    private List<Order> orders = new ArrayList<>();
    private int maxSize = 3;
    
    public static final List<String> TYPES = List.of("Сапоги", "Туфли", "Берцы");
    
    public synchronized void receiveOrder(Order order) {
        while (orders.size() >= maxSize) {
            try { wait(); } catch (InterruptedException e) {}
        }
        orders.add(order);
        System.out.println("Добавлена обувь на склад: " + order.id() + " " + order.type());
        notifyAll();
    }
    
    public synchronized void fulfillOrder(int consumerId) {
        while (orders.isEmpty()) {
            try { wait(); } catch (InterruptedException e) {}
        }
        Order order = orders.remove(0);
        System.out.println("Покупатель " + consumerId + " забрал: " + order.id() + " " + order.type());
        notifyAll();
    }
}

public class MainTask2 {
    public static void main(String[] args) throws InterruptedException {
        System.out.println("Задание 2");
        ShoeWarehouse warehouse = new ShoeWarehouse();
        int n = 10;
        
        new Thread(() -> {
            for (int i = 1; i <= n; i++) {
                warehouse.receiveOrder(new Order(
                    "Заказ-" + i,
                    ShoeWarehouse.TYPES.get((i-1) % 3),
                    1
                ));
                try { Thread.sleep(500); } catch (InterruptedException e) {}
            }
        }).start();
        
        int consumerCount = n / 5;
        for (int j = 0; j < consumerCount; j++) {
            final int consumerId = j + 1;
            new Thread(() -> {
                for (int i = 0; i < 5; i++) {
                    warehouse.fulfillOrder(consumerId);
                    try { Thread.sleep(800); } catch (InterruptedException e) {}
                }
            }).start();
        }
        
        Thread.sleep(10000);
    }
}