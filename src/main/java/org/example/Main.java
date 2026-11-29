import org.example.exception.DatabaseException;
import org.example.exception.PokeAPIException;
import org.example.network.PokeAPI;
import org.example.services.Database;
import org.example.vo.Pokemon;

import java.sql.SQLException;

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

    Integer mode;

    while(true){
        println("Inserisci 1, elimina 2, stampa tutto 3, esci 4");
        mode = Integer.parseInt(readln());

        switch(mode){
            case 1:
                println("Inserisci il nome: ");
                String name = readln();
                try{
                    Pokemon pokemon = api.getPokemon(name);
                    println(pokemon);
                    database.insertPokemon(pokemon);
                    println("Inserito con successo.");
                }catch (Exception _){
                }
                break;
            case 2:
                println("Inserisci il nome: ");
                name = readln();
                try {
                    database.removePokemon(name.toLowerCase());
                    println("Eliminato con successo.");
                } catch (DatabaseException _) {}
                break;
            case 3:
                try
                {
                    ArrayList<Pokemon> pokemons = database.getAllPokemons();
                    for(Pokemon pokemon : pokemons){
                        println(pokemon);
                    }
                }catch (Exception _){}
                break;
            case 4:
                exit(0);
        }
    }
}
