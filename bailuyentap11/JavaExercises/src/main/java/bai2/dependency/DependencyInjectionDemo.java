package bai2.dependency;

public class DependencyInjectionDemo {
    
    public static void main(String[] args) {
        
        // Tạo đối tượng Notification
        Notification notification = new Notification();
        
        // ===== GỬI EMAIL =====
        System.out.println("========== GỬI EMAIL ==========");
        EmailService emailService = new EmailService();
        notification.setMessageService(emailService);
        notification.sendNotification("Chào mừng bạn đến với ứng dụng!");
        
        // ===== GỬI SMS =====
        System.out.println("\n========== GỬI SMS ==========");
        SMSService smsService = new SMSService();
        notification.setMessageService(smsService);
        notification.sendNotification("Mã xác thực của bạn là: 123456");
    }
}