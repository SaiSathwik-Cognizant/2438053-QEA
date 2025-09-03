package main.java.com.example.myIde;

public class App {
    public static void main(String[] args) {
        String dbUrl = System.getProperty("db.url", "jdbc:mysql://localhost:3306/default");
        System.out.println("Using DB URL: " + dbUrl);
    }
}