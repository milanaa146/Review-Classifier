package adapter;

import application.ClassifyReviewUseCase;
import domain.Review;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import java.io.*;
import java.nio.charset.StandardCharsets;

public class ReviewController implements HttpHandler {
    private ClassifyReviewUseCase useCase;

    public ReviewController(ClassifyReviewUseCase useCase) {
        this.useCase = useCase;
    }

    @Override
    public void handle(HttpExchange exchange) throws IOException {
        if (exchange.getRequestMethod().equals("OPTIONS")) {
            exchange.getResponseHeaders().set("Access-Control-Allow-Origin", "*");
            exchange.getResponseHeaders().set("Access-Control-Allow-Methods", "POST, OPTIONS");
            exchange.getResponseHeaders().set("Access-Control-Allow-Headers", "Content-Type");
            exchange.sendResponseHeaders(204, -1);
            return;
        }
        // Разрешаем только POST запросы
        if (!exchange.getRequestMethod().equals("POST")) {
            sendResponse(exchange, 405, "{\"error\": \"Метод не разрешён\"}");
            return;
        }

        try {
            // Читаем тело запроса
            String body = new String(exchange.getRequestBody().readAllBytes(), StandardCharsets.UTF_8);
            
            // Простой парсинг JSON (ищем текст между кавычками после "text":)
            String text = extractTextFromJson(body);
            
            // Передаем в бизнес-логику
            Review review = useCase.execute(text);
            
            // Формируем ответ
            String response = "{\"category\": \"" + review.getCategory() + "\"}";
            sendResponse(exchange, 200, response);
            
        } catch (IllegalArgumentException e) {
            // Ошибка валидации (например, пустой текст)
            sendResponse(exchange, 400, "{\"error\": \"" + e.getMessage() + "\"}");
        } catch (Exception e) {
            // Любая другая ошибка
            sendResponse(exchange, 500, "{\"error\": \"Внутренняя ошибка сервера\"}");
        }
    }

    // Вспомогательный метод для вытаскивания текста из JSON
    private String extractTextFromJson(String json) {
        // Ищем "text": и берём всё до следующей кавычки
        int start = json.indexOf("\"text\"");
        if (start == -1) {
            throw new IllegalArgumentException("Поле 'text' не найдено в запросе");
        }
        start = json.indexOf(":", start) + 1;
        // Пропускаем пробелы и кавычку
        while (start < json.length() && (json.charAt(start) == ' ' || json.charAt(start) == '"')) {
            start++;
        }
        int end = json.indexOf("\"", start);
        if (end == -1) {
            throw new IllegalArgumentException("Некорректный JSON");
        }
        return json.substring(start, end);
    }

    // Вспомогательный метод для отправки ответа
    private void sendResponse(HttpExchange exchange, int code, String response) throws IOException {
        // Разрешаем запросы из браузера (CORS)
        exchange.getResponseHeaders().set("Access-Control-Allow-Origin", "*");
        exchange.getResponseHeaders().set("Content-Type", "application/json; charset=UTF-8");
        
        byte[] bytes = response.getBytes(StandardCharsets.UTF_8);
        exchange.sendResponseHeaders(code, bytes.length);
        try (OutputStream os = exchange.getResponseBody()) {
            os.write(bytes);
        }
    }
}