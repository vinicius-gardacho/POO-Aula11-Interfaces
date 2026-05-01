package Atividade3;

public class Recibo implements Imprimivel {
    private String detalhes;

    public Recibo(String detalhes) {
        this.detalhes = detalhes;
    }

    public String getDetalhes() {
        return detalhes;
    }

    public void setDetalhes(String detalhes) {
        this.detalhes = detalhes;
    }

    @Override
    public void imprimir() {
        System.out.println("Recibo: " + detalhes);
    }
}
