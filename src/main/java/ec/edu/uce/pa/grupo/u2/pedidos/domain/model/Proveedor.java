package ec.edu.uce.pa.grupo.u2.pedidos.domain.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.NamedNativeQueries;
import jakarta.persistence.NamedNativeQuery;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@NamedNativeQueries({
        @NamedNativeQuery(name = "Proveedor.buscarPorRazonSocialNamedNative", query = "SELECT * FROM proveedores p WHERE p.prov_razon_social = :razonSocial", resultClass = Proveedor.class),
        @NamedNativeQuery(name = "Proveedor.buscarPorCiudadNamedNative", query = "SELECT * FROM proveedores p WHERE p.prov_ciudad = :ciudad", resultClass = Proveedor.class)
})
@Entity
@Table(name = "proveedores")
public class Proveedor {

    @Id
    @SequenceGenerator(name = "proveedor_seq", sequenceName = "proveedor_seq_db", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "proveedor_seq")
    @Column(name = "prov_id")
    private Integer id;

    @Column(name = "prov_razon_social")
    private String razonSocial;

    @Column(name = "prov_telefono")
    private String telefono;

    @Column(name = "prov_direccion")
    private String direccion;

    @Column(name = "prov_ciudad")
    private String ciudad;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getRazonSocial() {
        return razonSocial;
    }

    public void setRazonSocial(String razonSocial) {
        this.razonSocial = razonSocial;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getCiudad() {
        return ciudad;
    }

    public void setCiudad(String ciudad) {
        this.ciudad = ciudad;
    }

    @Override
    public String toString() {
        return "Proveedor [id=" + id + ", razonSocial=" + razonSocial + ", telefono=" + telefono + ", direccion="
                + direccion + ", ciudad=" + ciudad + "]";
    }

}