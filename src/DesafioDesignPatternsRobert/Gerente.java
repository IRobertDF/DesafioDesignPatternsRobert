package DesafioDesignPatternsRobert;

public class Gerente extends Handler {

    @Override
    public void aprovarCompra(Compra compra) {
        if (compra.getValor() <= 1000) {
            System.out.println("Compra de R$ " + compra.getValor() + " aprovada pelo GERENTE.");
        } else if (proximo != null) {
            proximo.aprovarCompra(compra);
        }
    }
}
