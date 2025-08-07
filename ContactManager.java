import java.util.ArrayList;
import java.util.Scanner;

public class ContactManager {
    private ArrayList<Contact> contacts;

    public ContactManager() {
        contacts = new ArrayList<>();
    }

    public void addContact(Contact contact) {
        contacts.add(contact);
    }

    public void updateContact(String phoneNumber) {
        boolean found = false;
        Scanner scanner = new Scanner(System.in);
        for (Contact contact : contacts) {
            if (contact.getPhoneNumber().equals(phoneNumber)) {
                found = true;
                System.out.println("Liên hệ tìm thấy: " + contact);
                System.out.println("Nhập tên mới: ");
                String newName = scanner.nextLine();
                contact.setName(newName);
                System.out.println("Nhập email mới: ");
                String newEmail = scanner.nextLine();
                contact.setEmail(newEmail);
                System.out.println("Cập nhật thành công: " + contact);
                break;
            }
        }
    }

    public void deleteContact(String phoneNumber) {
        boolean found = false;
        Scanner scanner = new Scanner(System.in);
        for (Contact contact : contacts) {
            if (contact.getPhoneNumber().equals(phoneNumber)) {
                System.out.println("Liên hệ tìm thấy: " + contact);
                System.out.println("Bạn có chắc muốn xóa?(Y/N):");
                String confirm = scanner.nextLine();
                if (confirm.equals("Y")) {
                    contacts.remove(contact);
                    System.out.println("Xóa liên hệ thành công");
                } else {
                    System.out.println("Đã hủy thao tác xóa.");
                }
                found = true;
                break;
            }
        }
    }
    public void searchByName (String keyword){
        boolean found = false;
        System.out.println("Kết quả tìm kiếm theo tên chứa: \"" +  keyword + "\"");
        for (Contact contact : contacts) {
            if (contact.getName().toLowerCase().contains(keyword.toLowerCase())) {
                found = true;
                System.out.println(contact);
            }
        }
        if (!found) {
            System.out.println("Không tìm thấy liên hệ nào có tên chứa: " + keyword);
        }
    }

    public void displayAll () {
        if (contacts.isEmpty()) {
            System.out.println("Danh sách rỗng");
        } else {
            System.out.println("Danh sách:");
            for (Contact contact : contacts) {
                System.out.println(contact);
            }
        }
    }
}
