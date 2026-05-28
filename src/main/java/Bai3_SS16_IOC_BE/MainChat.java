package Bai3_SS16_IOC_BE;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class MainChat {
    public static void main(String[] args) {
        List<Message> chatHistory = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);

        DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");

        while (true) {
            System.out.println("Nhap ten nguoi gui (hoac 'exit' de thoat):");
            String sender = scanner.nextLine().trim();

            if (sender.equalsIgnoreCase("exit")) {
                System.out.println("Da thoat ung dung chat.");
                break;
            }

            System.out.println("Nhap noi dung tin nhan:");
            String content = scanner.nextLine().trim();

            chatHistory.add(new Message(sender, content, LocalDateTime.now()));

            System.out.println("Nhap 'history' de xem lich su, hoac 'filter' de loc tin nhan theo nguoi gui, hoac 'date' de loc theo ngay (Nhan Enter de bo qua):");
            String action = scanner.nextLine().trim();

            switch (action.toLowerCase()) {
                case "history":
                    System.out.println("Lich su chat:");
                    chatHistory.forEach(System.out::println);
                    break;

                case "filter":
                    System.out.println("Nhap ten nguoi gui de loc:");
                    String filterName = scanner.nextLine().trim();
                    System.out.println("Tin nhan tu " + filterName + ":");

                    chatHistory.stream()
                            .filter(m -> m.getSender().equalsIgnoreCase(filterName))
                            .forEach(System.out::println);
                    break;

                case "date":
                    System.out.println("Nhap ngay (dd-MM-yyyy):");
                    String dateStr = scanner.nextLine().trim();
                    try {
                        LocalDate filterDate = LocalDate.parse(dateStr, dateFormatter);
                        System.out.println("Tin nhan trong ngay " + filterDate + ":");

                        chatHistory.stream()
                                .filter(m -> m.getTimestamp().toLocalDate().equals(filterDate))
                                .forEach(System.out::println);

                    } catch (DateTimeParseException e) {
                        System.out.println("Loi: Dinh dang ngay khong hop le. Vui long dung dd-MM-yyyy.");
                    }
                    break;

                default:
                    break;
            }
        }
        scanner.close();
    }
}