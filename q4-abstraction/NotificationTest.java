// Name: Keith Annang Gogoh
// Student ID: 22471355
// Question 4: Abstraction

public class NotificationTest {

    public static void main(String[] args) {

        NotificationService service = new NotificationService();

        service.add(new SmsNotification(
                "0241234567",
                "Your lecture starts at 8 AM."));

        service.add(new EmailNotification(
                "student@example.com",
                "Your examination timetable is available."));

        service.add(new PushNotification(
                "tok_12345678",
                "You have a new faculty announcement."));

        service.add(new SmsNotification(
                "12345",
                "Invalid phone number test."));

        service.add(new EmailNotification(
                "student.example.com",
                "Invalid email address test."));

        service.add(new PushNotification(
                "tok_123",
                "Invalid device token test."));

        String longMessage = "A".repeat(170);

        service.add(new SmsNotification(
                "0559876543",
                longMessage));

        System.out.println("STUDENT NOTIFICATION SERVICE");
        System.out.println("----------------------------");

        double totalCost = service.sendAll();

        System.out.printf("%nTotal cost: GHS %.2f%n", totalCost);

        System.out.println("\nSCHEDULED NOTIFICATIONS");

        service.scheduleAll("2027-01-10 08:00");

        System.out.println("\nADDITIONAL SMS COST TESTS");

        SmsNotification sms160 = new SmsNotification(
                "0241234567", "A".repeat(160));

        SmsNotification sms161 = new SmsNotification(
                "0241234567", "A".repeat(161));

        System.out.printf("160 characters: GHS %.2f%n",
                sms160.getCost());

        System.out.printf("161 characters: GHS %.2f%n",
                sms161.getCost());
    }
}