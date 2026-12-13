package finance;

import org.junit.jupiter.api.Test;
import java.io.StringReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class TransactionCSVReaderTest {
    @Test
    void testReadTransactions() throws IOException {
        String csv = "date,amount,description\n01-01-2024,1000,Дохід\n"
                + "02-01-2024,-50,\"Кава, чай\"\n";
        List<Transaction> transactions = TransactionCSVReader.readTransactions(new StringReader(csv));
        assertEquals(2, transactions.size());
        assertEquals("01-01-2024", transactions.get(0).getDate());
        assertEquals(-50.0, transactions.get(1).getAmount(), 0.001);
        assertEquals("Кава, чай", transactions.get(1).getDescription());
    }

    @Test
    void testReadFile() throws IOException {
        Path file = Files.createTempFile("transactions", ".csv");
        try {
            Files.writeString(file, "01-01-2024,-100,Транспорт\n");
            List<Transaction> transactions = TransactionCSVReader.readTransactions(file.toString());
            assertEquals(1, transactions.size());
            assertEquals("Транспорт", transactions.get(0).getDescription());
        } finally {
            Files.deleteIfExists(file);
        }
    }
}
