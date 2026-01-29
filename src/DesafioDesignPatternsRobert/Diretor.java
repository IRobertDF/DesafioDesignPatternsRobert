package DesafioDesignPatternsRobert;

public class Diretor extends Handler {

    @Override
    public void aprovarCompra(Compra compra) {
        if (compra.getValor() <= 5000) {
            System.out.println("Compra de R$ " + compra.getValor() + " aprovada pelo DIRETOR.");
        } else if (proximo != null) {
            proximo.aprovarCompra(compra);
        }
    }
}
