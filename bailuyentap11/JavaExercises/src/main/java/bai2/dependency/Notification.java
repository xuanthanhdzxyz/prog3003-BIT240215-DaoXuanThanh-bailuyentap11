package bai2.dependency;

public class Notification {
    
    private MessageService messageService;
    
    // Setter Injection
    public void setMessageService(MessageService messageService) {
        this.messageService = messageService;
    }
    
    public void sendNotification(String message) {
        if (messageService != null) {
            messageService.sendMessage(message);
        } else {
            System.out.println("❌ Lỗi: Chưa cấu hình dịch vụ gửi tin nhắn!");
        }
    }
}