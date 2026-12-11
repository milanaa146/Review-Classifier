package adapter;

import domain.Review;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class LoggerAdapter {
    private String logPath;

    public LoggerAdapter(String logPath) {
        this.logPath = logPath;
        File parent = new File(logPath).getParentFile();
        if (parent != null) {
            parent.mkdirs();
        }
    }

    public void log(Review review) {
        // true = дописывать в конец файла, а не стирать старый
        try (FileWriter fw = new FileWriter(logPath, true)) {
            fw.write(review.getText() + " | " + review.getCategory() + "\n");
        } catch (IOException e) {
            // Если не удалось записать — просто выводим ошибку, программа не падает
            System.err.println("Ошибка записи в лог: " + e.getMessage());
        }
    }
}