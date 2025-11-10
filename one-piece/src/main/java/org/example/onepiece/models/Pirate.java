package org.example.onepiece.models;

import java.time.LocalDateTime;

public abstract class Pirate extends Persona {
    public String tripulacion;

    protected Pirate(int id, int uuid, String nombre, boolean fruta, boolean haki, boolean vivo, boolean activo, LocalDateTime createUp, LocalDateTime updateUp, Tipo tipo, double recompensa, String tripulacion) {
        super(id, uuid, nombre, fruta, haki, vivo, activo, createUp, updateUp, tipo, recompensa);{
            this.tripulacion = tripulacion;
        };
    }
}
