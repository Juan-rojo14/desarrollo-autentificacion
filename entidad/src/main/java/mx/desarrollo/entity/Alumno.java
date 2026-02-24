package mx.desarrollo.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.util.LinkedHashSet;
import java.util.Set;

@Entity
@Table(name = "alumno")
public class Alumno {
    @Size(max = 45)
    @NotNull
    @Column(name = "apellidos", nullable = false, length = 45)
    private String apellidos;
    @Size(max = 45)
    @NotNull
    @Column(name = "nombre", nullable = false, length = 45)
    private String nombre;
    @NotNull
    @Column(name = "matricula", nullable = false)
    private Integer matricula;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idalumno", nullable = false)
    private Integer id;
    @OneToMany(mappedBy = "idAlumno")
    private Set<mx.desarrollo.entity.Usuario> usuarios = new LinkedHashSet<>();

    public String getApellidos() {
        return apellidos;
    }

    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Integer getMatricula() {
        return matricula;
    }

    public void setMatricula(Integer matricula) {
        this.matricula = matricula;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Set<mx.desarrollo.entity.Usuario> getUsuarios() {
        return usuarios;
    }

    public void setUsuarios(Set<mx.desarrollo.entity.Usuario> usuarios) {
        this.usuarios = usuarios;
    }

}