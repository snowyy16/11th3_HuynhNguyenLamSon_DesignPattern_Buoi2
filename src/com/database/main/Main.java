package com.database.main;
import com.database.manager.DatabaseManager;

public class Main {
    public static void main(String[] args) {
        // Lấy instance duy nhất (Singleton) và khởi tạo MySQL (Factory)
        DatabaseManager manager = DatabaseManager.getInstance("MYSQL");
        manager.query("SELECT * FROM ChatPulse_Users");

        // Thử lấy lại instance lần nữa
        DatabaseManager sameManager = DatabaseManager.getInstance("POSTGRES");
        System.out.println("Có phải cùng 1 instance không? " + (manager == sameManager));
    }
}