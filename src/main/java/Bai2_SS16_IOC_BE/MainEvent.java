package Bai2_SS16_IOC_BE;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class MainEvent {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<Event> eventList = new ArrayList<>();

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm");

        while (true) {
            System.out.println("Nhap ten su kien (hoac 'exit' de thoat):");
            String name = scanner.nextLine().trim();

            if (name.equalsIgnoreCase("exit")) {
                break;
            }

            if (name.isEmpty()) {
                System.out.println("Can not enter empty string");
                continue;
            }

            LocalDateTime startDate = null;
            while (startDate == null) {
                System.out.println("Nhap thoi gian bat dau (dd-MM-yyyy HH:mm):");
                String startStr = scanner.nextLine().trim();
                try {
                    startDate = LocalDateTime.parse(startStr, formatter);
                } catch (DateTimeParseException e) {
                    System.out.println("Enter not valid date");
                }
            }

            LocalDateTime endDate = null;
            while (endDate == null) {
                System.out.println("Nhap thoi gian ket thuc (dd-MM-yyyy HH:mm):");
                String endStr = scanner.nextLine().trim();
                try {
                    endDate = LocalDateTime.parse(endStr, formatter);

                    if (endDate.isBefore(startDate)) {
                        System.out.println("Loi: Thoi gian ket thuc khong the dien ra truoc thoi gian bat dau");
                        endDate = null;
                    }
                } catch (DateTimeParseException e) {
                    System.out.println("Enter not valid date");
                }
            }

            eventList.add(new Event(name, startDate, endDate));
        }

        System.out.println("Danh sach su kien:");
        for (Event event : eventList) {
            System.out.println(event.toString());
        }

        scanner.close();
    }
}
