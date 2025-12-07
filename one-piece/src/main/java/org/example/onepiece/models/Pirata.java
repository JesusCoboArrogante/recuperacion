package org.example.onepiece.models;

import java.time.LocalDateTime;

public class Pirata extends Pirate {

    public Pirata(int id, int uuid, String nombre, boolean fruta, boolean haki, boolean vivo, boolean activo, LocalDateTime createUp, LocalDateTime updateUp, Tipo tipo, double recompensa, String tripulacion) {
        super(id, uuid, nombre, fruta, haki, vivo, activo, createUp, updateUp, tipo, recompensa,tripulacion);
    }


    @Override
    public void reclamar() {
        System.out.println("Envia la cabeza del "+ Tipo.Pirata + " "+ this.nombre + " a la " + Tipo.Marine);
    }
}
