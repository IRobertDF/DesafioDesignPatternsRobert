package DesafioDesignPatternsRobert;

public class CEO extends Handler {

    @Override
    public void aprovarCompra(Compra compra) {
        System.out.println("Compra de R$ " + compra.getValor() + " aprovada pelo CEO.");
    }
}
