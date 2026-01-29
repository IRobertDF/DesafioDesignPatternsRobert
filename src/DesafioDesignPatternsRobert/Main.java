package DesafioDesignPatternsRobert;

public class Main {

    public static void main(String[] args) {

        Handler gerente = new Gerente();
        Handler diretor = new Diretor();
        Handler ceo = new CEO();

        gerente.setProximo(diretor).setProximo(ceo);

        gerente.aprovarCompra(new Compra(500));
        gerente.aprovarCompra(new Compra(3000));
        gerente.aprovarCompra(new Compra(10000));
    }
}
