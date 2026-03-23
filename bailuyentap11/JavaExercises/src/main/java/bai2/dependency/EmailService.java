package bai2.dependency;

public class EmailService implements MessageService {
    
    @Override
    public void sendMessage(String message) {
        System.out.println("📧 Đang gửi EMAIL: " + message);
        System.out.println("✅ Email đã được gửi thành công!");
        System.out.println("---");
    }
}