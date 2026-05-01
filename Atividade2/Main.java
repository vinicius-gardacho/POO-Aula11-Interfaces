package Atividade2;

public class Main {
    public static void main(String[] args) {
        Usuario usuario = new Usuario("João", "123456");
        Administrador administrador = new Administrador("Maria", "654321");

        System.out.println("Usuário autenticado: " + usuario.autenticar("123456"));
        System.out.println("Administrador autenticado: " + administrador.autenticar("654321"));
    }
}
