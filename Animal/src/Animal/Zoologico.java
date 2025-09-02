package Animal;

public class Zoologico {
    public static void main(String[] args){
        Cachorro labrador = new Cachorro();
        labrador.setNome("Nicole");
        labrador.setRaca("Labrador");
        labrador.setHabitat("casa");
        labrador.setIdade(14);
        labrador.setPeso(12);

        System.out.printf("\n Nome: " + labrador.getNome() + "\n Raca: " + labrador.getRaca() + "\n Habitat: " + labrador.getHabitat() + "\n Idade: " + labrador.getIdade() + "\n Peso: " + labrador.getPeso() + "\n" + labrador.emitirSom() + "\n" + labrador.alimentar());

        Gato nibirin = new Gato();
        nibirin.setHabitat("apartamento");
        nibirin.setIdade(4);
        nibirin.setNome("Nibirin");
        nibirin.setPeso(8);
        nibirin.setCor("Branco");

        System.out.printf("\n\n Nome: " + nibirin.getNome() + "\nHabitat: " + nibirin.getHabitat() + "\n Idade: " + nibirin.getIdade() + "\n Peso: " + nibirin.getPeso() + "\n Cor: " + nibirin.getCor() + "\n" + nibirin.emitirSom() + "\n" + nibirin.alimentar());

        Leao rex = new Leao();
        rex.setNome("Rex");
        rex.setHabitat("Africa");
        rex.setIdade(6);
        rex.setPeso(50);
        rex.setTamanhoJuba(3);

        System.out.printf("\n\n Nome: " + rex.getNome() + "\n Raca:" + rex.getHabitat() + "\n Idade:" + rex.getIdade() + "\n Peso: " + rex.getPeso() + "\n tamanhoJuba: " + rex.getTamanhoJuba() + "\n" + rex.emitirSom() + "\n" + rex.alimentar());
    }
}