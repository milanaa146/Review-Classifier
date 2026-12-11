package test;

import application.ClassifyReviewUseCase;
import domain.ModelPort;
import domain.Review;
import adapter.LoggerAdapter;

public class ClassifyReviewUseCaseTest {
    public static void main(String[] args) {
        System.out.println("Запуск юнит-тестов...");
        testEmptyTextThrowsException();
        testSuccessfulClassification();
        System.out.println("Все юнит-тесты прошли успешно (Self-validating)!");
    }

    // Тест 1: Проверка валидации (Изолированный тест, без реальных файлов)
    private static void testEmptyTextThrowsException() {
        // --- ARRANGE (Подготовка) ---
        // Создаем заглушку (mock) для модели
        ModelPort mockModel = text -> "normal";
        // Создаем заглушку для логгера, которая НИЧЕГО не делает (чтобы не писать в реальный файл)
        LoggerAdapter mockLogger = new LoggerAdapter("test.log") {
            @Override 
            public void log(Review r) { 
                // Пустая реализация для изоляции теста
            }
        };
        ClassifyReviewUseCase useCase = new ClassifyReviewUseCase(mockModel, mockLogger);

        // --- ACT (Действие) и ASSERT (Проверка) ---
        try {
            useCase.execute(""); // Пытаемся передать пустой текст
            // Если код дошел сюда, значит ошибка НЕ была выброшена (это плохо)
            throw new AssertionError("Ожидалась IllegalArgumentException при пустом тексте, но её не было!");
        } catch (IllegalArgumentException e) {
            // Ожидаемое поведение: ошибка поймана, тест пройден
            if (!e.getMessage().contains("пустым")) {
                throw new AssertionError("Неверное сообщение ошибки: " + e.getMessage());
            }
        }
    }

    // Тест 2: Проверка успешной классификации
    private static void testSuccessfulClassification() {
        // --- ARRANGE (Подготовка) ---
        ModelPort mockModel = text -> text.toLowerCase().contains("ужасный") ? "critical" : "normal";
        LoggerAdapter mockLogger = new LoggerAdapter("test.log") {
            @Override 
            public void log(Review r) { 
                // Пустая реализация
            }
        };
        ClassifyReviewUseCase useCase = new ClassifyReviewUseCase(mockModel, mockLogger);

        // --- ACT (Действие) ---
        Review result = useCase.execute("Товар хороший и отличный");
        
        // --- ASSERT (Проверка) ---
        if (!"normal".equals(result.getCategory())) {
            throw new AssertionError("Ожидалась категория 'normal', получено: " + result.getCategory());
        }
        if (!"Товар хороший и отличный".equals(result.getText())) {
            throw new AssertionError("Текст отзыва был изменен!");
        }
    }
}