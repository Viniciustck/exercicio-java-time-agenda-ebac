import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;


public class Agenda {

    public static void main(String[] args) {

        LocalDateTime dataAtual = LocalDateTime.of(2025, 11, 13, 18, 41, 00);
        Evento meuEvento = new Evento(
                "Reunião de Alinhamento Semanal",
                dataAtual,
                DiaDaSemana.QUINTA
        );

        System.out.println("Evento original criado:");
        meuEvento.exibirEvento();


        LocalDateTime novaData = meuEvento.getDataHora().plusDays(5);
        meuEvento.setDataHora(novaData);

        System.out.println("\n--- Evento 5 dias no futuro ---");
        System.out.println("Nova Data/Hora: " + novaData.format(
                DateTimeFormatter.ofPattern("dd/MM/yyyy 'às' HH:mm"))
        );

        System.out.println("\n--- Conversão de Fuso Horário ---");

        // Fuso de São Paulo (BRT é um apelido, o ID oficial é "America/Sao_Paulo")
        ZoneId fusoSaoPaulo = ZoneId.of("America/Sao_Paulo");

        ZoneId fusoGmt = ZoneId.of("GMT");


        ZonedDateTime dataHoraEmSaoPaulo = meuEvento.getDataHora().atZone(fusoSaoPaulo);


        ZonedDateTime dataHoraEmGmt = dataHoraEmSaoPaulo.withZoneSameInstant(fusoGmt);


        DateTimeFormatter fusoFormatter = DateTimeFormatter.ofPattern("dd/MM/yyyy 'às' HH:mm:ss z");


        System.out.println("Horário de São Paulo (BRT): " + dataHoraEmSaoPaulo.format(fusoFormatter));
        System.out.println("Horário em GMT (UTC): " + dataHoraEmGmt.format(fusoFormatter));
    }
}
