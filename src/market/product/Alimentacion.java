package market.product;

import market.IContenedor;
import market.IProducto;
import market.container.Contenedor;
import market.enums.Categoria;

public abstract class Alimentacion extends Producto{

    public Alimentacion(String referencia, int peso, int volumen) {

        super(referencia, peso, volumen);
    }

    @Override
    public Categoria getCategoria() {
        return Categoria.ALIMENTACION;
    }

    @Override
    public boolean esCompatible(IProducto p) {
        return Categoria.ALIMENTACION.equals(p.getCategoria());
    }

    public abstract boolean estaCaducado();
}
