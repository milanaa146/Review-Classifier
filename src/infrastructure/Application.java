package infrastructure;

import adapter.*;
import application.ClassifyReviewUseCase;
import com.sun.net.httpserver.HttpServer;
import java.io.FileInputStream;
import java.net.InetSocketAddress;
import java.util.Properties;

public class Application {
    public static void main(String[] args) throws Exception {
        // 1. Читаем настройки из файла
        Properties config = new Properties();
        config.load(new FileInputStream("config.properties"));
        
        String modelPath = config.getProperty("model.path");
        String logPath = config.getProperty("log.path");
        int port = Integer.parseInt(config.getProperty("server.port"));
        
        // 2. Создаем компоненты (собираем приложение)
        ModelAdapter modelAdapter = new ModelAdapter(modelPath);
        LoggerAdapter loggerAdapter = new LoggerAdapter(logPath);
        ClassifyReviewUseCase useCase = new ClassifyReviewUseCase(modelAdapter, loggerAdapter);
        
        // 3. Запускаем HTTP-сервер
        HttpServer server = HttpServer.create(new InetSocketAddress(port), 0);
        server.createContext("/api/reviews/classify", new ReviewController(useCase));
        server.start();
        
        System.out.println("Сервер успешно запущен на порту " + port);
    }
}