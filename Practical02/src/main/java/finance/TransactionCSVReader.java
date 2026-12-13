package finance;

import java.io.*;
import java.net.URI;
import java.net.URLConnection;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public abstract class TransactionCSVReader {
    public static List<Transaction> readTransactions(String filePath) throws IOException {
        if (filePath.startsWith("http://") || filePath.startsWith("https://")) {
            URLConnection connection = URI.create(filePath).toURL().openConnection();
            connection.setConnectTimeout(10000);
            connection.setReadTimeout(10000);
            try (Reader reader = new InputStreamReader(connection.getInputStream(), StandardCharsets.UTF_8)) {
                return readTransactions(reader);
            }
        }
        try (Reader reader = Files.newBufferedReader(Path.of(filePath), StandardCharsets.UTF_8)) {
            return readTransactions(reader);
        }
    }

    public static List<Transaction> readTransactions(Reader reader) throws IOException {
        List<Transaction> transactions = new ArrayList<>();
        BufferedReader br = new BufferedReader(reader);
        String line;
        int lineNumber = 0;
        boolean first = true;
        while ((line = br.readLine()) != null) {
            lineNumber++;
            if (lineNumber == 1) line = line.replaceFirst("^\uFEFF", "");
            if (line.isBlank()) continue;
            List<String> values = splitLine(line);
            if (first) {
                first = false;
                String name = values.get(0).trim();
                if (name.equalsIgnoreCase("date") || name.equalsIgnoreCase("дата")) continue;
            }
            if (values.size() < 3) throw new IOException("Некоректний рядок CSV: " + lineNumber);
            try {
                String description = String.join(",", values.subList(2, values.size())).trim();
                transactions.add(new Transaction(values.get(0).trim(),
                        Double.parseDouble(values.get(1).trim()), description));
            } catch (NumberFormatException e) {
                throw new IOException("Некоректна сума у рядку " + lineNumber, e);
            }
        }
        return transactions;
    }

    private static List<String> splitLine(String line) throws IOException {
        List<String> values = new ArrayList<>();
        StringBuilder value = new StringBuilder();
        boolean quoted = false;
        for (int i = 0; i < line.length(); i++) {
            char c = line.charAt(i);
            if (c == '"') {
                if (quoted && i + 1 < line.length() && line.charAt(i + 1) == '"') {
                    value.append('"');
                    i++;
                } else {
                    quoted = !quoted;
                }
            } else if (c == ',' && !quoted) {
                values.add(value.toString());
                value.setLength(0);
            } else {
                value.append(c);
            }
        }
        if (quoted) throw new IOException("Незакриті лапки у CSV");
        values.add(value.toString());
        return values;
    }
}
