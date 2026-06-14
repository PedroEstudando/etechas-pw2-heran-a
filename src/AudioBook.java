public class AudioBook extends Livro {

    private String narrador;

    public void setNarrador(String narrador) {
        this.narrador = narrador;
    }

    public void exibir() {
        super.exibir();
        System.out.println("Narrador: " + narrador);
    }
}