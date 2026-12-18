package model;

public class Cliente {

    private int id;
    private String nombre;
    private String ciudad;
    private String email;

    public Cliente(String ciudad, String nombre, String email) {
        this.ciudad = ciudad;
        this.nombre = nombre;
        this.email = email;
    }

    public Cliente(int id, String ciudad,  String nombre, String email) {
        this.id = id;
        this(ciudad,nombre,email);
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCiudad() {
        return ciudad;
    }

    public void setCiudad(String ciudad) {
        this.ciudad = ciudad;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    @Override
    public String toString() {
        return "Cliente{" +
                "id=" + id +
                ", nombre='" + nombre + '\'' +
                ", ciudad='" + ciudad + '\'' +
                ", email='" + email + '\'' +
                '}' + "\n";
    }
}
