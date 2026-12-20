package battleship;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.io.IOException;
import java.lang.reflect.Type;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/**
 * Scoreboard (tabela de pontuações) do jogo.
 * <p>
 * Guarda os resultados dos jogos terminados no ficheiro {@code data/scoreboard.json}
 * e permite consultá-los ordenados pelo menor número de jogadas.
 */
public class Scoreboard {

    /** Ficheiro JSON onde os resultados são guardados. */
    private static final Path FILE = Path.of("data", "scoreboard.json");
    /** Conversor entre objetos Java e JSON. */
    private static final Gson GSON = new Gson();

    /**
     * Lê os resultados guardados no ficheiro JSON.
     *
     * @return a lista de resultados, ou uma lista vazia se o ficheiro não existir
     *         ou não puder ser lido
     */
    public static List<ScoreEntry> load() {
        try {
            if (!Files.exists(FILE)) {
                return new ArrayList<>();
            }
            Type type = new TypeToken<List<ScoreEntry>>() {}.getType();
            List<ScoreEntry> list = GSON.fromJson(Files.readString(FILE), type);
            return list == null ? new ArrayList<>() : list;
        } catch (IOException e) {
            System.out.println("Erro a ler o scoreboard: " + e.getMessage());
            return new ArrayList<>();
        }
    }

    /**
     * Acrescenta o resultado de um jogo, com a data e hora atuais, e grava o ficheiro JSON.
     *
     * @param moves número de jogadas que foram necessárias para ganhar o jogo
     */
    public static void add(int moves) {
        List<ScoreEntry> list = load();
        String date = LocalDateTime.now()
                .format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm"));
        list.add(new ScoreEntry(date, moves));
        try {
            Files.createDirectories(FILE.getParent());
            Files.writeString(FILE, GSON.toJson(list));
        } catch (IOException e) {
            System.out.println("Erro a gravar o scoreboard: " + e.getMessage());
        }
    }

    /**
     * Mostra na consola todos os resultados, ordenados do menor para o maior
     * número de jogadas.
     */
    public static void show() {
        List<ScoreEntry> list = load();
        if (list.isEmpty()) {
            System.out.println("Ainda não há jogos no scoreboard.");
            return;
        }
        list.sort(Comparator.comparingInt(ScoreEntry::getMoves));
        System.out.println("===== SCOREBOARD =====");
        int pos = 1;
        for (ScoreEntry e : list) {
            System.out.println(pos++ + ". " + e);
        }
    }
}