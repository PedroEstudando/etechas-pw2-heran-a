public class LivroImpresso extends Livro {

    private int paginas;

    public void setPaginas(int paginas) {
        this.paginas = paginas;
    }

    public double getTaxaEnvio() {
        return preco * 0.07;
    }

    public double getTotal() {
        return preco + getTaxaEnvio();
    }

    public void exibir() {
        super.exibir();
        System.out.println("Páginas: " + paginas);
        System.out.println("Taxa de envio: R$ " + getTaxaEnvio());
        System.out.println("Total: R$ " + getTotal());
    }
}