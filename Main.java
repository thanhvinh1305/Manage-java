import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ContactManager contactmanager = new ContactManager();
        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.println("=====MENU=====");
            System.out.println("1. Xem danh sách");
            System.out.println("2. Thêm mới");
            System.out.println("3. Cập nhật");
            System.out.println("4. Xóa");
            System.out.println("5. Tìm kiếm theo tên");
            System.out.println("0. Thoát");
            System.out.println("==============");
            System.out.println("Chọn chức năng:");
            int choice = scanner.nextInt();
        switch (choice) {
            case 1:
                contactmanager.displayAll();
                break;
            case 2:
                scanner.nextLine();
                System.out.println("Nhập tên: ");
                String name = scanner.nextLine();
                System.out.println("Nhập số điện thoại: ");
                String phoneNumber = scanner.nextLine();
                System.out.println("Nhập email: ");
                String email = scanner.nextLine();
                Contact contact = new Contact(name, phoneNumber, email);
                contactmanager.addContact(contact);
                System.out.println(">>>>Thêm thành công");
                break;
            case 3:
                scanner.nextLine();
                System.out.println("Nhập số điện thoại cần cập nhật:");
                String phoneToUpdate = scanner.nextLine();
                contactmanager.updateContact(phoneToUpdate);
                break;
            case 4:
                scanner.nextLine();
                System.out.println("Nhập số điện thoại cần xóa:");
                String phoneToDelete = scanner.nextLine();
                contactmanager.deleteContact(phoneToDelete);
                break;
            case 5:
                scanner.nextLine();
                System.out.println("Nhập từ khóa hoặc tên cần tìm: ");
                String keyword =  scanner.nextLine();
                contactmanager.searchByName(keyword);
                break;
            }
        }
    }
}
