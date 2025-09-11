import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ElectionResults {
        public static void main(String[] args) {
            String filename = "C:\\Users\\macie\\IdeaProjects\\untitled9\\src\\1.csv";
            Map<String, Integer> candidateVotes = new HashMap<>();

            try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
                String header = br.readLine();
                if (header == null) return;

                // Dziel nagłówek na części
                String[] headers = header.split(",");
                // Lista nazwisk kandydatów zaczyna się od indeksu 3
                List<String> candidates = Arrays.asList(Arrays.copyOfRange(headers, 3, headers.length));

                // Inicjalizacja mapy dla każdego kandydata
                for (String candidate : candidates) {
                    candidateVotes.put(candidate, 0);
                }

                String line;
                while ((line = br.readLine()) != null) {
                    String[] parts = line.split(",");
                    // Głosy zaczynają się od czwartego elementu
                    for (int i = 3; i < parts.length; i++) {
                        int votes = 0;
                        try {
                            votes = Integer.parseInt(parts[i]);
                        } catch (NumberFormatException e) {
                            // Można dodać obsługę błędu, np. zignorować, napisać ostrzeżenie
                        }
                        String candidate = candidates.get(i - 3);
                        candidateVotes.put(candidate, candidateVotes.get(candidate) + votes);
                    }
                }

            } catch (IOException e) {
                System.err.println("Błąd odczytu pliku: " + e.getMessage());
            }

            // Posortuj mapę malejąco po liczbie głosów i wypisz dwóch najlepszych
            candidateVotes.entrySet().stream()
                    .sorted(Map.Entry.<String, Integer>comparingByValue().reversed())
                    .limit(2)
                    .forEach(entry ->
                            System.out.println(entry.getKey() + ": " + entry.getValue() + " głosów")
                    );
        }
    }

