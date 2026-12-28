package teste;

public class Humano extends SerVivo {

    public Humano() {
        super(18);
    }

    @Override
    public void respirar() {
        System.out.println("Inalando e Exalando");
    }
}
