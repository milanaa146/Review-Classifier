package application;

import domain.ModelPort;
import domain.Review;
import adapter.LoggerAdapter;

public class ClassifyReviewUseCase {
    private ModelPort modelPort;
    private LoggerAdapter logger;

    public ClassifyReviewUseCase(ModelPort modelPort, LoggerAdapter logger) {
        this.modelPort = modelPort;
        this.logger = logger;
    }

    public Review execute(String text) {
        // 1. Проверяем, что текст не пустой
        if (text == null || text.trim().isEmpty()) {
            throw new IllegalArgumentException("Текст отзыва не может быть пустым");
        }

        // 2. Создаем объект отзыва
        Review review = new Review(text);

        // 3. Классифицируем через модель
        String category = modelPort.classify(text);
        review.setCategory(category);

        // 4. Записываем в лог
        logger.log(review);

        // 5. Возвращаем результат
        return review;
    }
}