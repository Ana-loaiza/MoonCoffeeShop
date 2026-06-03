package model;

public class Promocion {

    private int id;
    private String nombre;
    private String descripcion;
    private double precioPromocional;

    public Promocion() {
    }

    public Promocion(int id,
                     String nombre,
                     String descripcion,
                     double precioPromocional) {

        this.id = id;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.precioPromocional = precioPromocional;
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

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public double getPrecioPromocional() {
        return precioPromocional;
    }

    public void setPrecioPromocional(double precioPromocional) {
        this.precioPromocional = precioPromocional;
    }

    @Override
    public String toString() {

        return "Promocion{" +
                "nombre='" + nombre + '\'' +
                ", precioPromocional=" + precioPromocional +
                '}';
    }
}