package battleship;

/**
 * Representa um resultado guardado no scoreboard: a data em que o jogo terminou
 * e o número de jogadas que foram necessárias para o ganhar.
 */
public class ScoreEntry {
    /** Data e hora do fim do jogo, no formato {@code yyyy-MM-dd HH:mm}. */
    private String date;
    /** Número de jogadas (rajadas) feitas durante o jogo. */
    private int moves;

    /**
     * Cria um novo resultado.
     *
     * @param date  data e hora do fim do jogo
     * @param moves número de jogadas feitas
     */
    public ScoreEntry(String date, int moves) {
        this.date = date;
        this.moves = moves;
    }

    /**
     * Devolve a data e hora do fim do jogo.
     *
     * @return a data do jogo
     */
    public String getDate() { return date; }

    /**
     * Devolve o número de jogadas feitas durante o jogo.
     *
     * @return o número de jogadas
     */
    public int getMoves() { return moves; }

    /**
     * Devolve uma representação textual do resultado, por exemplo
     * {@code "2026-12-20 10:30 - 25 jogadas"}.
     *
     * @return o resultado em texto
     */
    @Override
    public String toString() {
        return date + " - " + moves + " jogadas";
    }
}
