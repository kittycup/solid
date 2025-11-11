
interface Validator {
    boolean validate(String order);
}

interface PriceCalculator {
    double calculate(String order);
}

interface OrderRepository {
    void save(String order);
}

interface OrderHandler {
    void process(String order);
}

class SimpleValidator implements Validator {
    public boolean validate(String order) {
        System.out.println("Validating order: " + order);
        return !order.isEmpty();
    }
}

class BasicPriceCalculator implements PriceCalculator {
    public double calculate(String order) {
        double price = 100.0; // fixed price for simplicity
        System.out.println("Calculated price: " + price);
        return price;
    }
}

class DatabaseOrderRepository implements OrderRepository {
    public void save(String order) {
        System.out.println("Saving order to database: " + order);
    }
}

class OnlineOrderHandler implements OrderHandler {
    public void process(String order) {
        System.out.println("Processing Online Order: " + order);
    }
}

class StoreOrderHandler implements OrderHandler {
    public void process(String order) {
        System.out.println("Processing Store Order: " + order);
    }
}

class OrderProcessor {
    private Validator validator;
    private PriceCalculator calculator;
    private OrderRepository repository;
    private OrderHandler handler;

    public OrderProcessor(Validator v, PriceCalculator c, OrderRepository r, OrderHandler h) {
        this.validator = v;
        this.calculator = c;
        this.repository = r;
        this.handler = h;
    }

    public void processOrder(String order) {
        if (validator.validate(order)) {
            calculator.calculate(order);
            handler.process(order);
            repository.save(order);
            System.out.println("Order processed successfully!\n");
        } else {
            System.out.println("Invalid order!");
        }
    }
}

public class Question3 {
    public static void main(String[] args) {

        Validator validator = new SimpleValidator();
        PriceCalculator calculator = new BasicPriceCalculator();
        OrderRepository repo = new DatabaseOrderRepository();
        OrderHandler onlineHandler = new OnlineOrderHandler();

        OrderProcessor processor = new OrderProcessor(validator, calculator, repo, onlineHandler);
        processor.processOrder("Order #101");

        
        processor = new OrderProcessor(validator, calculator, repo, new StoreOrderHandler());
        processor.processOrder("Order #202");
    }
}
