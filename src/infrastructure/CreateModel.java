package infrastructure;

import java.io.*;
import java.util.*;

public class CreateModel {
    public static void main(String[] args) throws Exception {
        // Создаем словарь слов с весами
        Map<String, Double> weights = new HashMap<>();
        
        // Негативные слова (отрицательный вес)
        weights.put("ужасный", -2.0);
        weights.put("сломался", -1.5);
        weights.put("плохой", -1.0);
        weights.put("отвратительный", -2.5);
        weights.put("разочарован", -1.5);
        
        // Позитивные слова (положительный вес)
        weights.put("отличный", 2.0);
        weights.put("хороший", 1.5);
        weights.put("прекрасный", 2.0);
        weights.put("доволен", 1.5);
        weights.put("рекомендую", 1.0);
        
        // Создаем папку models, если её нет
        new File("models").mkdirs();
        
        // Сохраняем словарь в файл
        try (ObjectOutputStream oos = new ObjectOutputStream(
                new FileOutputStream("models/sentiment_v1.bin"))) {
            oos.writeObject(weights);
        }
        
        System.out.println("Модель успешно создана в models/sentiment_v1.bin");
    }
}