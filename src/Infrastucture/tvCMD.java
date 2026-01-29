package Infrastucture;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class tvCMD {

    public static void tvWriteLog(String tvMensaje, String tvTipoEvento) {
        String tvFechaHora = LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss"));
        String tvLogLinea = String.format("[%s] %s: %s", tvFechaHora, tvTipoEvento, tvMensaje);

        System.out.println(tvLogLinea);

        try (FileWriter tvFw = new FileWriter("src\\DataAccess\\DataFiles\\ExoTracer.txt", true);
             PrintWriter tvPw = new PrintWriter(tvFw)) {
            tvPw.println(tvLogLinea);
        } catch (IOException e) {
            System.err.println("Error escribiendo en ExoTracer: " + e.getMessage());
        }
    }
}