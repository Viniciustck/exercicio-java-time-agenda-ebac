import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Evento {

    private String nome;
    private LocalDateTime dataHora;
    private DiaDaSemana diaDaSemana;

    private static final DateTimeFormatter FORMATADOR =
            DateTimeFormatter.ofPattern("dd/MM/yyyy 'às' HH:mm:ss");

    public Evento(String nome, LocalDateTime dataHora, DiaDaSemana diaDaSemana) {
        this.nome = nome;
        this.dataHora = dataHora;
        this.diaDaSemana = diaDaSemana;
    }

    public void exibirEvento() {
        System.out.println("---------------------------------");
        System.out.println("Evento: " + this.nome);
        System.out.println("Dia: " + this.diaDaSemana);
        System.out.println("Data/Hora: " + this.dataHora.format(FORMATADOR));
        System.out.println("---------------------------------");
    }


    public LocalDateTime getDataHora() {
        return dataHora;
    }

    public void setDataHora(LocalDateTime dataHora) {
        this.dataHora = dataHora;
    }

    public String getNome() {
        return nome;
    }
}