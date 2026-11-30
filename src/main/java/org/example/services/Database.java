package org.example.services;

import org.example.exception.DatabaseException;
import org.example.vo.Pokemon;
import org.example.vo.SlotType;
import org.example.vo.TipoAPI;

import java.sql.*;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;

public class Database {
    private static Database instance;

    public static Database getInstance() throws DatabaseException {
        if (instance == null) {
            instance = new Database();
        }
        return instance;
    }

    private String url = "jdbc:sqlite:C:/Users/12999304/Desktop/Pokedex/src/main/resources/database.db";
    private Connection connection;

    private Database(){
        try {
            connection = DriverManager.getConnection(url);
        }catch (SQLException e){
            throw new DatabaseException("Database", e.getMessage());
        }
    }

    public void insertPokemon(Pokemon pokemon) throws DatabaseException {
        try{
            if(connection == null || !connection.isValid(5)) {
                throw new SQLException("connection is invalid");
            }

            if (isPokemonInDatabase(pokemon.name)) {
                return;
            }

            //Inserimento nella tabella pokemon
            String query = "insert into pokemon(id, nome, hp) values (?, ?, ?)";
            PreparedStatement statement = connection.prepareStatement(query);
            statement.setInt(1, Integer.parseInt(pokemon.id));
            statement.setString(2, pokemon.name);
            statement.setInt(3, pokemon.hp);
            statement.execute();

            //Inserimento Tipo se non esiste
            for (SlotType slot : pokemon.types) {
                TipoAPI tipo = slot.type;
                if (!isTypeInDatabase(slot.type)) {
                    query = "insert into tipo(name, url) values(?, ?)";
                    statement = connection.prepareStatement(query);
                    statement.setString(1, tipo.name);
                    statement.setString(2, tipo.Url);
                    statement.execute();
                }
                //Inserimento Relazione
                query = "insert into appartiene(pokemonId, nameType, slot) values (?, ?, ?)";
                statement = connection.prepareStatement(query);
                statement.setInt(1, Integer.parseInt(pokemon.id));
                statement.setString(2, tipo.name);
                statement.setString(3, slot.slot);
                statement.execute();
            }
        }catch (SQLException e){
            throw new DatabaseException("Database", e.getMessage());
        }
    }

    public void removePokemon(String name) throws DatabaseException {
        try{
            if (connection == null || !connection.isValid(5)) {
                throw new SQLException("connection is invalid");
            }

            String query = "delete from pokemon where nome = ?";
            PreparedStatement statement = connection.prepareStatement(query);
            statement.setString(1, name);
            statement.execute();
        }catch (SQLException e){
            throw new DatabaseException("Database", e.getMessage());
        }
    }

    public ArrayList<Pokemon> getAllPokemons() throws DatabaseException {
        try {
            if(connection == null || !connection.isValid(5)) {
                throw new SQLException("connection is invalid");
            }
        }catch (SQLException e){
            throw new DatabaseException("Database", e.getMessage());
        }

        Map<String, Pokemon> pokemons = new LinkedHashMap<>();

        String query =
                "select * " +
                "from pokemon as p inner join appartiene as a on p.id = a.pokemonId " +
                "inner join tipo as t on a.nameType = t.name ";
        try {
            PreparedStatement statement = connection.prepareStatement(query);
            ResultSet resultSet = statement.executeQuery();
            while (resultSet.next()) {
                Pokemon pokemon;
                if (!pokemons.containsKey(resultSet.getString("nome"))) {
                    pokemon = new Pokemon(
                            String.valueOf(resultSet.getInt("id")),
                            resultSet.getString("nome"),
                            resultSet.getInt("hp")
                    );
                    pokemons.put(pokemon.name, pokemon);
                } else {
                    pokemon = pokemons.get(resultSet.getString("nome"));
                }

                TipoAPI tipo = new TipoAPI(
                        resultSet.getString("name"),
                        resultSet.getString("url")
                );
                SlotType slotType = new SlotType(
                        resultSet.getString("slot"),
                        tipo
                );

                pokemon.types.add(slotType);
                pokemons.put(pokemon.name, pokemon);
            }
        }catch (SQLException e){
            throw new DatabaseException("Database", e.getMessage());
        }

        return new ArrayList<>(pokemons.values());
    }

    public Pokemon getPokemon(String name) throws DatabaseException {
        try {
            if(connection == null || !connection.isValid(5)) {
                throw new SQLException("connection is invalid");
            }
        }catch (SQLException e){
            throw new DatabaseException("Database", e.getMessage());
        }

        Pokemon pokemon = null;

        String query =
                "select * " +
                        "from pokemon as p inner join appartiene as a on p.id = a.pokemonId " +
                        "inner join tipo as t on a.nameType = t.name " +
                        "where p.nome = ?";

        try{
            PreparedStatement statement = connection.prepareStatement(query);
            statement.setString(1, name);
            ResultSet resultSet = statement.executeQuery();
            while (resultSet.next()) {
                if(pokemon == null) {
                    pokemon = new Pokemon(
                            String.valueOf(resultSet.getInt("id")),
                            resultSet.getString("nome"),
                            resultSet.getInt("hp")
                    );
                }
                TipoAPI tipo = new TipoAPI(
                        resultSet.getString("name"),
                        resultSet.getString("url")
                );
                SlotType slotType = new SlotType(
                        resultSet.getString("slot"),
                        tipo
                );
                pokemon.types.add(slotType);
            }
        }catch (SQLException e){
            throw new DatabaseException("Database", e.getMessage());
        }
        return pokemon;
    }

    public boolean isPokemonInDatabase(String nome) throws SQLException {
        if(connection == null || !connection.isValid(5)) {
            throw new SQLException("connection is invalid");
        }

        String query = "select * from pokemon where nome = ?";
        PreparedStatement statement = connection.prepareStatement(query);
        statement.setString(1, nome);
        ResultSet resultSet = statement.executeQuery();
        if(resultSet.next()) {
            return true;
        }
        return false;
    }

    public boolean isTypeInDatabase(TipoAPI tipo) throws SQLException {
        if(connection == null || !connection.isValid(5)) {
            throw new SQLException("connection is invalid");
        }

        String query = "select * from tipo where name = ?";
        PreparedStatement statement = connection.prepareStatement(query);
        statement.setString(1, tipo.name);
        ResultSet resultSet = statement.executeQuery();
        if(resultSet.next()) {
            return true;
        }
        return false;
    }
}
