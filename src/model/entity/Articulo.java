package model.entity;

import javax.persistence.*;
import java.math.BigDecimal;
import java.math.RoundingMode;

@Entity
@Table(name = "articulos")
public class Articulo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(name = "codigo_articulo", length = 20, nullable = false, unique = true)
    private String codigoArticulo;

    @Column(length = 100, nullable = false)
    private String descripcion;

    @Column(name = "descripcion_corta", length = 50)
    private String descripcionCorta;

    // NUEVO: Código catálogo del proveedor
    @Column(name = "codigo_catalogo_proveedor", length = 20)
    private String codigoCatalogoProveedor;

    @Column(name = "precio_compra", precision = 10, scale = 2)
    private BigDecimal precioCompra;

    @Column(name = "precio_venta", precision = 10, scale = 2, nullable = false)
    private BigDecimal precioVenta;

    @Column(name = "stock_actual", nullable = false)
    private int stockActual = 0;

    @Column(name = "stock_minimo")
    private int stockMinimo = 0;

    @Column(name = "stock_maximo")
    private int stockMaximo = 0;

    @Column(name = "iva_aplicable", precision = 4, scale = 2)
    private BigDecimal ivaAplicable = new BigDecimal("21.00");

    @Column(name = "unidad_medida", length = 10)
    private String unidadMedida = "UNIDAD";

    @Column(name = "activo")
    private boolean activo = true;

    @Column(length = 500)
    private String observaciones;

    // NUEVO: Campo para imagen del artículo
    @Lob
    @Column(name = "imagen")
    private byte[] imagen;

    // Relación con Proveedor (opcional)
    @ManyToOne
    @JoinColumn(name = "proveedor_id")
    private Proveedor proveedor;

    // Constantes
    public static final BigDecimal IVA_POR_DEFECTO = new BigDecimal("21.00");
    public static final String UNIDAD_MEDIDA_DEFAULT = "UNIDAD";
    public static final int STOCK_MINIMO_DEFAULT = 0;
    public static final int STOCK_MAXIMO_DEFAULT = 0;
    public static final int STOCK_ACTUAL_DEFAULT = 0;

    // Constructores
    public Articulo() {
        inicializarValoresPorDefecto();
    }

    public Articulo(String codigoArticulo, String descripcion, BigDecimal precioVenta) {
        this.codigoArticulo = codigoArticulo;
        this.descripcion = descripcion;
        setPrecioVenta(precioVenta);
        inicializarValoresPorDefecto();
    }

    // Método para inicializar valores por defecto
    private void inicializarValoresPorDefecto() {
        this.stockActual = STOCK_ACTUAL_DEFAULT;
        this.stockMinimo = STOCK_MINIMO_DEFAULT;
        this.stockMaximo = STOCK_MAXIMO_DEFAULT;
        this.ivaAplicable = IVA_POR_DEFECTO;
        this.unidadMedida = UNIDAD_MEDIDA_DEFAULT;
        this.activo = true;
        this.imagen = null; // Inicializar imagen como null
    }

    // Getters y Setters con validaciones
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getCodigoArticulo() { return codigoArticulo; }
    public void setCodigoArticulo(String codigoArticulo) {
        this.codigoArticulo = codigoArticulo != null ? codigoArticulo.trim() : "";
    }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion != null ? descripcion.trim() : "";
    }

    public String getDescripcionCorta() { return descripcionCorta; }
    public void setDescripcionCorta(String descripcionCorta) {
        this.descripcionCorta = descripcionCorta != null ? descripcionCorta.trim() : null;
    }

    public BigDecimal getPrecioCompra() { return precioCompra; }
    public void setPrecioCompra(BigDecimal precioCompra) {
        this.precioCompra = precioCompra != null ?
                precioCompra.setScale(2, RoundingMode.HALF_UP) : null;
    }

    public BigDecimal getPrecioVenta() { return precioVenta; }
    public void setPrecioVenta(BigDecimal precioVenta) {
        if (precioVenta == null) {
            throw new IllegalArgumentException("El precio de venta no puede ser nulo");
        }
        this.precioVenta = precioVenta.setScale(2, RoundingMode.HALF_UP);
    }

    public int getStockActual() { return stockActual; }
    public void setStockActual(int stockActual) {
        this.stockActual = Math.max(stockActual, 0);
    }

    public int getStockMinimo() { return stockMinimo; }
    public void setStockMinimo(int stockMinimo) {
        this.stockMinimo = Math.max(stockMinimo, 0);
    }

    public int getStockMaximo() { return stockMaximo; }
    public void setStockMaximo(int stockMaximo) {
        this.stockMaximo = Math.max(stockMaximo, 0);
    }

    public BigDecimal getIvaAplicable() { return ivaAplicable; }
    public void setIvaAplicable(BigDecimal ivaAplicable) {
        this.ivaAplicable = (ivaAplicable != null) ?
                ivaAplicable.setScale(2, RoundingMode.HALF_UP) : IVA_POR_DEFECTO;
    }

    public String getUnidadMedida() { return unidadMedida; }
    public void setUnidadMedida(String unidadMedida) {
        this.unidadMedida = unidadMedida != null ? unidadMedida : UNIDAD_MEDIDA_DEFAULT;
    }

    public boolean isActivo() { return activo; }
    public void setActivo(boolean activo) { this.activo = activo; }

    public String getObservaciones() { return observaciones; }
    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones != null ? observaciones.trim() : null;
    }


    // NUEVO: Getter y Setter para imagen
    public byte[] getImagen() {return imagen;}

    public void setImagen(byte[] imagen) {this.imagen = imagen;}

    public String getCodigoCatalogoProveedor() { return codigoCatalogoProveedor; }

    public void setCodigoCatalogoProveedor(String codigoCatalogoProveedor) { this.codigoCatalogoProveedor = codigoCatalogoProveedor; }

    public Proveedor getProveedor() { return proveedor; }
    public void setProveedor(Proveedor proveedor) { this.proveedor = proveedor; }

    // Métodos de negocio/validación
    public boolean necesitaReponer() {
        return stockActual <= stockMinimo && stockMinimo > 0;
    }

    public boolean excedeStockMaximo() {
        return stockMaximo > 0 && stockActual > stockMaximo;
    }

    public BigDecimal getPrecioVentaConIva() {
        if (precioVenta == null) return BigDecimal.ZERO;

        BigDecimal iva = ivaAplicable.divide(new BigDecimal("100"), 4, RoundingMode.HALF_UP);
        BigDecimal importeIva = precioVenta.multiply(iva);
        return precioVenta.add(importeIva).setScale(2, RoundingMode.HALF_UP);
    }

    public boolean tieneProveedor() {
        return proveedor != null;
    }

    // NUEVO: Método para verificar si tiene imagen
    public boolean tieneImagen() {
        return imagen != null && imagen.length > 0;
    }

    // Método para validar el artículo
    public boolean esValido() {
        return codigoArticulo != null && !codigoArticulo.trim().isEmpty() &&
                descripcion != null && !descripcion.trim().isEmpty() &&
                precioVenta != null && precioVenta.compareTo(BigDecimal.ZERO) >= 0;
    }

    @Override
    public String toString() {
        return String.format("%s - %s",
                codigoArticulo != null ? codigoArticulo : "SIN CÓDIGO",
                descripcion != null ? descripcion : "SIN DESCRIPCIÓN");
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        Articulo articulo = (Articulo) o;
        return codigoArticulo != null &&
                codigoArticulo.equals(articulo.codigoArticulo);
    }

    @Override
    public int hashCode() {
        return codigoArticulo != null ? codigoArticulo.hashCode() : 0;
    }

}