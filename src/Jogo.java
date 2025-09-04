import java.time.LocalDate;
import java.util.Date;

public class Jogo {
    String titulo;
    String plataforma;
    LocalDate dataLancamento;

    @Override
    public String toString() {
        return "Jogo{" +
                "titulo='" + titulo + '\'' +
                ", plataforma='" + plataforma + '\'' +
                ", dataLancamento=" + dataLancamento +
                '}';
    }
}
