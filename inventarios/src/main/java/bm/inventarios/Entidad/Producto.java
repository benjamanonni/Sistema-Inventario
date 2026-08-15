package bm.inventarios.Entidad;

import jakarta.persistence.*;
import lombok.Getter;

@Getter
@Entity
public class Producto {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String descripcion;
    private double precio;
    private int cantidad;

    public Producto(Integer id,String descripcion,double precio,int cantidad){
        this.id=id;
        this.descripcion=descripcion;
        this.precio=precio;
        this.cantidad=cantidad;
    }
    //contructor vacio para hibernate
    public Producto(){
    }

    @Override
    public String toString() {
        return "Producto{" +
                "cantidad=" + cantidad +
                ", id=" + id +
                ", descripcion='" + descripcion + '\'' +
                ", precio=" + precio +
                '}';
    }
}
