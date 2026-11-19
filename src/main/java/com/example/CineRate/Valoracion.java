package com.example.CineRate;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Valoracion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long PeliculaID;
    private String tipoVotante;
    private boolean positiva;
    public Valoracion() {}
    public Valoracion (Long peliculaID, String tipoVotante, boolean positiva) {
        this.PeliculaID = peliculaID;
        this.tipoVotante = tipoVotante;
        this.positiva = positiva;
    }

    public Long getId () {return id;}
    public void setId(Long id) {this.id = id;}

    public Long getPeliculaId() { return PeliculaID; }
    public void setPeliculaId(Long peliculaId) { this.PeliculaID = peliculaId; }

    public String getTipoVotante() {return tipoVotante;}
    public void setTipoVotante(String tipoVotante) {this.tipoVotante = tipoVotante;}

    public boolean isPositiva() {return positiva;}
    public void setPositiva(boolean positiva) {this.positiva = positiva;}
}
