package adapter;

import domain.ModelPort;
import java.io.FileInputStream;
import java.io.ObjectInputStream;
import java.util.HashMap;
import java.util.Map;

public class ModelAdapter implements ModelPort {
    private Map<String, Double> weights;

    // Путь к модели приходит из конфига, а не прописан в коде
    public ModelAdapter(String modelPath) throws Exception {
        weights = new HashMap<>();
        
        // try-with-resources: файл закроется сам, даже если будет ошибка
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(modelPath))) {
            weights = (Map<String, Double>) ois.readObject();
        }
    }

    @Override
    public String classify(String text) {
        double score = 0;
        for (String word : text.toLowerCase().split(" ")) {
            if (weights.containsKey(word)) {
                score += weights.get(word);
            }
        }
        return score > 0 ? "normal" : "critical";
    }
}