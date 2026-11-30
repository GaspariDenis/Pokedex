import org.example.exception.DatabaseException;
import org.example.network.PokeAPI;
import org.example.services.Database;
import org.example.vo.Pokemon;

import static java.lang.IO.println;
import static java.lang.IO.readln;
import static java.lang.System.exit;

void main() {
    PokeAPI api = PokeAPI.getInstance();
    Database database = null;
    try{
        database = Database.getInstance();
    }catch(DatabaseException e){
        exit(-1);
    }

    println("Inserisci il nome: ");
    String name = readln();
    try {
        Pokemon pokemon;
        if(database.isPokemonInDatabase(name)){
            println("Pokemon già presente nel database.");
            pokemon = database.getPokemon(name);
        }else{
            pokemon = api.getPokemon(name);
            database.insertPokemon(pokemon);
        }
        println(pokemon);
    } catch (Exception _) {}
}
