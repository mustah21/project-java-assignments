public class CustomerGenerator {

    void generateCustomers(ServicePoint servicePoint, int count) {
        for (int i = 0; i < count; i++) {
            Customer c2 = new Customer();
            servicePoint.addToQueue(c2);
            System.out.println("Generated Customer ID: " + c2.getId());
        }
        System.out.println(count + " customers added to the queue.\n");
    }
    public static void main(String[] args) throws InterruptedException {
        ServicePoint sp = new ServicePoint();
        CustomerGenerator generator = new CustomerGenerator();

        generator.generateCustomers(sp, 5);

        sp.serve();
    }

}
