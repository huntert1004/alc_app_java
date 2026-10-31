package repository;

import com.opencsv.CSVReader;
import com.opencsv.CSVWriter;
import com.opencsv.exceptions.CsvException;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import model.Batch;

/** Holds all batches and reads/writes them to batch.csv. */
public class BatchRepository {
    private static final Path FILE = Path.of("batch.csv");
    private final ObservableList<Batch> batches = FXCollections.observableArrayList();

    public ObservableList<Batch> getBatches() { return batches; }

    public void add(Batch batch) {
        batches.add(batch);
        save();
    }

    /** Reads every row of the CSV and fills a Batch object for each. */
    public void load() {
        if (!Files.exists(FILE)) return;

        try (var reader = new CSVReader(Files.newBufferedReader(FILE, StandardCharsets.UTF_8))) {
            List<String[]> rows = reader.readAll();
            batches.clear();
            for (String[] row : rows) {
                batches.add(Batch.fromCsvRow(row));
            }
        } catch (IOException | CsvException | RuntimeException e) {
            System.out.println("Could not load " + FILE + ": " + e.getMessage());
        }
    }

    public void save() {
        try (var writer = new CSVWriter(Files.newBufferedWriter(FILE, StandardCharsets.UTF_8))) {
            for (Batch b : batches) {
                writer.writeNext(b.toCsvRow());
            }
        } catch (IOException e) {
            System.out.println("Could not save " + FILE + ": " + e.getMessage());
        }
    }
}