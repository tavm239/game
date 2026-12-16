import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;

public class progress {
    private static final String way = "progress.txt";

    public static int record = 0;
    public static boolean secondCarBought = false;

    static {
        load();
    }

    private static void load() {
        if (!Files.exists(Paths.get(way))) return;

        try (BufferedReader br = Files.newBufferedReader(Paths.get(way))) {
            String recordLine = br.readLine();
            String carLine = br.readLine();
            if (recordLine == null || carLine == null) return;

            record = Math.max(0, Integer.parseInt(recordLine.trim()));
            secondCarBought = Boolean.parseBoolean(carLine.trim());
        } catch (IOException | NumberFormatException e) {
            System.out.println("Не удалось прочитать сохранение");
        }
    }

    public static void save() {
        String temp = way + ".tmp";
        try {
            try (BufferedWriter bw = Files.newBufferedWriter(Paths.get(temp))) {
                bw.write(String.valueOf(record));
                bw.newLine();
                bw.write(String.valueOf(secondCarBought));
            }

            Files.move(Paths.get(temp), Paths.get(way), StandardCopyOption.REPLACE_EXISTING);
        } catch (IOException e) {
            System.out.println("Не удалось записать сохранение");
        }
    }

    public static void updateRecord(int meters) {
        if (meters > record) {
            record = meters;
            save();
        }
    }
}
