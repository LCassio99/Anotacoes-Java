public class LeitorDeAnotacao {
    public static void main(String[] args) {
        Class<Usuario> classe = Usuario.class;

        // Verifica se a classe tem a anotação
        if (classe.isAnnotationPresent(Tabela.class)) {
            // Obtém a anotação
            Tabela anotacao = classe.getAnnotation(Tabela.class);

            // Mostra o valor da anotação
            System.out.println("Nome da tabela: " + anotacao.value());
        } else {
            System.out.println("A classe não possui a anotação @Tabela.");
        }
    }
}
