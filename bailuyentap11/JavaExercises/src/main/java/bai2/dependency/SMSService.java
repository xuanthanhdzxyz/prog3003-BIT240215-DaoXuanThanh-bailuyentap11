package bai2.dependency;

public class SMSService implements MessageService {
    
    @Override
    public void sendMessage(String message) {
        System.out.println("📱 Đang gửi SMS: " + message);
        System.out.println("✅ SMS đã được gửi thành công!");
        System.out.println("---");
    }
}