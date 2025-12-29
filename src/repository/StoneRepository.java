package repository;

import exception.DataLoadException;
import model.PreciousStone;
import model.Stone;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public final class StoneRepository {
    private final Path dataPath;

    public StoneRepository(Path dataPath) {
        this.dataPath = dataPath;
    }

    public List<Stone> loadStones() {
        try (BufferedReader br = Files.newBufferedReader(dataPath)) {
            List<Stone> result = new ArrayList<>();
            String header = br.readLine();
            if (header == null) {
                throw new DataLoadException("Файл данных пустой: " + dataPath);
            }
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length < 4) {
                    continue;
                }
                String name = parts[0].trim();
                int weight = Integer.parseInt(parts[1].trim());
                double price = Double.parseDouble(parts[2].trim());
                double transparency = Double.parseDouble(parts[3].trim());
                PreciousStone stone = new PreciousStone(name, weight, price, transparency, "неизвестно");
                result.add(stone);
            }
            return result;
        } catch (IOException | NumberFormatException e) {
            throw new DataLoadException("Не удалось загрузить данные: " + e.getMessage(), e);
        }
    }
}
