package com.iestp.sistemaveterinaria.modelo;

import jakarta.persistence.*;

@Entity
@Table(name = "veterinarios")
public class Veterinario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 50)
    private String nombre;
    
    @Column(nullable = false, length = 50)
    private String apellido;
    
    @Column(nullable = false, length = 40)
    private String especialidad;

    @Column(nullable = false, length = 9)
    private String telefono;
    
    @Column(nullable = false)
    private Boolean disponible;

    public Veterinario () { }  // constructor vacío: Hibernate lo necesita para crear objetos al leer filas

    public Veterinario (String nombre, String apellido, String especialidad, String telefono, Boolean disponible  ) {
        // constructor "de negocio": no recibe id, porque lo asigna la base de datos al guardar
      
    	this.nombre = nombre;
        this.apellido = apellido;
        this.telefono = telefono;
        this. especialidad =  especialidad;
        this.disponible  = disponible ;
       
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getApellido() { return apellido; }
    public void setApellido(String apellido) { this.apellido = apellido; }
    
    public String getEspecialidad() { return especialidad; }
    public void setEspecialidad(String especialidad) { this.especialidad = especialidad; }

    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }
    
    public Boolean getDisponible() { return disponible; }
    public void setDisponible(Boolean disponible) { this.disponible = disponible; }

    
}
