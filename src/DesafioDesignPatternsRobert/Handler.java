package DesafioDesignPatternsRobert;

public abstract class Handler{

    protected Handler proximo;

    public Handler setProximo(Handler proximo) {
        this.proximo = proximo;
        return proximo;
    }

    public abstract void aprovarCompra(Compra compra);
}