package org.example.onepiece;

import org.example.onepiece.models.Marina;
import org.example.onepiece.models.Pirata;
import org.example.onepiece.models.Rango;
import org.example.onepiece.models.Tipo;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.time.LocalDateTime;

@SpringBootApplication
public class OnePieceApplication {

    public static void main(String[] args) {
        SpringApplication.run(OnePieceApplication.class, args);
        LocalDateTime dia = LocalDateTime.now();
        Pirata luffy = new Pirata(
                1, 1001, "Luffy", true, true, true, true, dia, dia, Tipo.Pirata, 20.000, "mugiwara");
        luffy.reclamar();
        System.out.println(luffy.id + " " + luffy.tripulacion + " " + luffy.updateUp + " " + luffy.recompensa );

            Marina garp = new Marina(
                    2,1001,"garp",false, true, true,true, dia, dia, Tipo.Marine,30.000, Rango.VICEALMIRANTE);
            garp.reclamar();

        System.out.println(garp.rango);
    }





}
