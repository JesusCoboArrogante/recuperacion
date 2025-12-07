package org.example.onepiece.models;
import java.time.LocalDateTime;

public abstract class Persona {
    public int id;
    public int uuid;
    public String nombre;
    public boolean fruta;
    public boolean haki;
    public boolean activo;
    public boolean vivo;
    public LocalDateTime createUp;
    public LocalDateTime updateUp;
    public Tipo tipo;
    public double  recompensa;

    protected Persona(
            int id, int uuid, String nombre, boolean fruta, boolean haki, boolean vivo, boolean activo, LocalDateTime createUp, LocalDateTime updateUp, Tipo tipo, double recompensa)
    {
        this.id = id;
        this.uuid = uuid;
        this.nombre = nombre;
        this.fruta = fruta;
        this.haki = haki;
        this.vivo = vivo;
        this.activo = activo;
        this.createUp = createUp;
        this.updateUp = updateUp;
        this.tipo = tipo;
        this.recompensa = recompensa;
    }
    public abstract void reclamar();
}
