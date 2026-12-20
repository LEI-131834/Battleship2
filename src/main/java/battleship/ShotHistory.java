// 129854 - Guilherme - LEI-129854
// Ficha 3 (2A, passo 9): cheiro Shotgun Surgery provocado e depois corrigido.
// Correcao: ShotHistory deixa de depender de IPosition (guarda as coordenadas como texto),
// pelo que IPosition volta a ter 25 classes dependentes (<= limite 25).
package battleship;

import java.util.ArrayList;
import java.util.List;

/**
 * Histórico dos tiros disparados durante um jogo.
 * <p>
 * As coordenadas são guardadas como texto (por exemplo {@code "C7"}), para que
 * esta classe não dependa de {@link IPosition}.
 */
public class ShotHistory {
    /** Coordenadas dos tiros disparados, pela ordem em que foram registados. */
    private final List<String> shots = new ArrayList<>();

    /**
     * Regista um novo tiro no histórico.
     *
     * @param coordinate coordenada do tiro, por exemplo {@code "C7"}
     */
    public void register(String coordinate) {
        shots.add(coordinate);
    }

    /**
     * Devolve o número de tiros registados até ao momento.
     *
     * @return o número de tiros no histórico
     */
    public int count() {
        return shots.size();
    }
}
