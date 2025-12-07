package org.example.onepiece.models;

import javax.print.attribute.standard.PrinterMakeAndModel;
import java.time.LocalDateTime;

public abstract class Marine extends Persona {
     public Rango rango;
    protected Marine(int id, int uuid, String nombre, boolean fruta, boolean haki, boolean vivo, boolean activo, LocalDateTime createUp, LocalDateTime updateUp, Tipo tipo, double recompensa, Rango rango) {
        super(id, uuid, nombre, fruta, haki, vivo, activo, createUp, updateUp, tipo, recompensa);
        this.rango = rango;
    }
}
