public class Main {
    public static void main(String[] args) {
        
        Pokemon pokemon_1 = new Pokemon();
        pokemon_1.Id = 25;
        pokemon_1.Nombre = "Pikachu";
        pokemon_1.PuntosVida = 100.0;
        pokemon_1.Tipos = new String[]{"Eléctrico"};
	pokemon_1.Entrenador = "Ash Ketchum";

        
        Pokemon pokemon_2 = new Pokemon();
        pokemon_2.Id = 4;
        pokemon_2.Nombre = "Charmander";
        pokemon_2.PuntosVida = 80.0;
        pokemon_2.Tipos = new String[]{"Fuego"};
	pokemon_2.Entrenador = "Ash Ketchum";

}
}