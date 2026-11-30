package com.iestp.sistemaveterinaria.modelo;

import jakarta.persistence.*;

@Entity
@Table(name = "duenos")
public class Dueno {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 50)
    private String nombre;
    
    @Column(nullable = false, length = 50)
    private String apellido;
    
    @Column(nullable = false, length = 9)
    private String telefono;

    @Column(nullable = false, length = 50)
    private String email;
    
    @Column(nullable = false, length = 60)
    private String direccion;

    public Dueno () { }  // constructor vacío: Hibernate lo necesita para crear objetos al leer filas

    public Dueno (String nombre, String apellido, String email, String telefono, String direccion ) {
        // constructor "de negocio": no recibe id, porque lo asigna la base de datos al guardar
      
    	this.nombre = nombre;
        this.apellido = apellido;
        this.telefono = telefono;
        this.email = email;
        this.direccion = direccion;
       
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getApellido() { return apellido; }
    public void setApellido(String apellido) { this.apellido = apellido; }
    
    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    
    public String getDireccion() { return direccion; }
    public void setDireccion(String direccion) { this.direccion = direccion; }

    
}