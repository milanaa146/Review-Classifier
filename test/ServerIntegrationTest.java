package test;

import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Scanner;

public class ServerIntegrationTest {
    public static void main(String[] args) throws Exception {
        System.out.println("Запуск интеграционных тестов...");
        
        testPositiveReview();              // Вызываем первый тест
        testEmptyTextReturnsError();       // Вызываем второй тест
        
        System.out.println("Все интеграционные тесты прошли успешно!");
    }

    // Тест 1: Позитивный отзыв - 200 OK + category "normal"
    private static void testPositiveReview() throws Exception {
        System.out.println("Тест 1: Позитивный отзыв...");
        
        // --- ARRANGE ---
        URL url = new URL("http://localhost:8080/api/reviews/classify");
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
        conn.setRequestMethod("POST");
        conn.setRequestProperty("Content-Type", "application/json; utf-8");
        conn.setDoOutput(true);

        String jsonInputString = "{\"text\": \"Товар отличный, очень доволен\"}";

        // --- ACT ---
        try (OutputStream os = conn.getOutputStream()) {
            byte[] input = jsonInputString.getBytes("utf-8");
            os.write(input, 0, input.length);
        }

        // --- ASSERT ---
        int responseCode = conn.getResponseCode();
        if (responseCode != 200) {
            throw new AssertionError("Ожидался код ответа 200 OK, получено: " + responseCode);
        }

        try (Scanner scanner = new Scanner(conn.getInputStream(), "utf-8")) {
            String response = scanner.useDelimiter("\\A").next();
            if (!response.contains("\"category\"")) {
                throw new AssertionError("В ответе сервера нет поля 'category': " + response);
            }
            if (!response.contains("normal")) {
                throw new AssertionError("Ожидалась категория 'normal' для позитивного отзыва, получено: " + response);
            }
        }
        
        System.out.println("Тест 1 пройден!");
    }

    // Тест 2: Пустой текст - ошибка 400
    private static void testEmptyTextReturnsError() throws Exception {
        System.out.println("Тест 2: Пустой текст...");
        
        // --- ARRANGE ---
        URL url = new URL("http://localhost:8080/api/reviews/classify");
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
        conn.setRequestMethod("POST");
        conn.setRequestProperty("Content-Type", "application/json; utf-8");
        conn.setDoOutput(true);

        String jsonInputString = "{\"text\": \"\"}";
        
        // --- ACT ---
        try (OutputStream os = conn.getOutputStream()) {
            byte[] input = jsonInputString.getBytes("utf-8");
            os.write(input, 0, input.length);
        }
        
        // --- ASSERT ---
        int responseCode = conn.getResponseCode();
        if (responseCode != 400) {
            throw new AssertionError("Ожидался код ответа 400, получено: " + responseCode);
        }

        try (Scanner scanner = new Scanner(conn.getErrorStream(), "utf-8")) {
            String response = scanner.useDelimiter("\\A").next();
            if (!response.contains("\"error\"")) {
                throw new AssertionError("В ответе сервера нет поля 'error': " + response);
            }
        }
        
        System.out.println("Тест 2 пройден!");
    }
}