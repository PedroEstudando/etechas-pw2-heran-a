public class TestaLivros {

    public static void main(String[] args) {

        LivroImpresso livro = new LivroImpresso();

        livro.setTitulo("Pai Rico, Pai Pobre");
        livro.setAutor("Robert Kiyosaki");
        livro.setPreco(100.00);
        livro.setPaginas(197);

        livro.exibir();

        System.out.println("\n------------------\n");

        AudioBook audio = new AudioBook();

        audio.setTitulo("Pai Rico, Pai Pobre");
        audio.setAutor("Robert Kiyosaki");
        audio.setPreco(100.00);
        audio.setNarrador("Marcelo Sanches");

        audio.exibir();
    }
}