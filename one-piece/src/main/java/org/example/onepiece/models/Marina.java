package org.example.onepiece.models;

import java.time.LocalDateTime;

public class Marina extends Marine{
    public Marina(int id, int uuid, String nombre, boolean fruta, boolean haki, boolean vivo, boolean activo, LocalDateTime createUp, LocalDateTime updateUp, Tipo tipo, double recompensa, Rango rango) {
        super(id, uuid, nombre, fruta, haki, vivo, activo, createUp, updateUp, tipo, recompensa, rango);
    }

    @Override
    public void reclamar() {
        System.out.println("Envia la cabeza de " + this.nombre + " a Cross Guild ");
    }
}
