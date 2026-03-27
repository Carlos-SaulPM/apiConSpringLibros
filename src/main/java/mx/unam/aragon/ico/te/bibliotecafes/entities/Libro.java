package mx.unam.aragon.ico.te.bibliotecafes.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

@Entity
public class Libro {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @NotBlank(message = "El título es obligatorio")
    private String titulo;
    @NotBlank(message = "El autor es obligatorio")
    private String autor;
    @NotBlank(message = "La editorial es obligatoria")
    private String editorial;
    @Email(message = "El correo electrónico debe ser válido")
    private String correoElectronicoEditorial;
    @Positive(message = "El precio debe ser positivo")
    private float precio;
    @NotBlank(message = "El género es obligatorio")
    private String genero;

    public Libro() {
    }

    public Libro(Integer id, String titulo, String autor, String editorial, String correoElectronicoEditorial, float precio, String genero) {
        this.id = id;
        this.titulo = titulo;
        this.autor = autor;
        this.editorial = editorial;
        this.correoElectronicoEditorial = correoElectronicoEditorial;
        this.precio = precio;
        this.genero = genero;
    }

    @Override
    public String toString() {
        return "Libro{" +
                "id=" + id +
                ", titulo='" + titulo + '\'' +
                ", autor='" + autor + '\'' +
                ", editorial='" + editorial + '\'' +
                ", correoElectronicoEditorial='" + correoElectronicoEditorial + '\'' +
                ", precio=" + precio +
                ", genero='" + genero + '\'' +
                '}';
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public String getEditorial() {
        return editorial;
    }

    public void setEditorial(String editorial) {
        this.editorial = editorial;
    }

    public String getCorreoElectronicoEditorial() {
        return correoElectronicoEditorial;
    }

    public void setCorreoElectronicoEditorial(String correoElectronicoEditorial) {
        this.correoElectronicoEditorial = correoElectronicoEditorial;
    }

    public float getPrecio() {
        return precio;
    }

    public void setPrecio(float precio) {
        this.precio = precio;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

}
