// Name: Asantewaa Benedicta Addae | Student ID: 22457122 | Question 4
public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();
        String longMessage = "Reminder: the DCIT 201 lab session has moved. ".repeat(4);

        service.add(new SmsNotification("0241234567", "Fees deadline is Friday."));
        service.add(new SmsNotification("0209876543", longMessage));
        service.add(new SmsNotification("12345", "This number is wrong."));
        service.add(new EmailNotification("student@st.ug.edu.gh", "Your results are now available on the portal."));
        service.add(new PushNotification("tok_abc12345", "Class starts in 10 minutes."));

        System.out.println("Long SMS length: " + longMessage.length());
        double total = service.sendAll();
        System.out.printf("Total cost: GHS %.2f%n", total);
        service.scheduleAll("2027-01-15 08:00");
    }
}
