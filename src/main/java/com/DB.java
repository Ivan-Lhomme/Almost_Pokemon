package com;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.sql.*;


public class DB {
    private Connection connection;

    public DB() {
        //connection
        final String DB_URL = "jdbc:mysql://localhost:3306/almost_pokemon";
        final String USER = "root";
        final String PASS = "";

        try {
            connection = DriverManager.getConnection(DB_URL, USER, PASS);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private ResultSet executeQuery(String query) {
        try {
            Statement stmt = connection.createStatement();
            ResultSet rs = stmt.executeQuery(query);

            return rs;
        } catch (SQLException e) {
            System.err.println(e);
            e.printStackTrace();
        }

        return null;
    }
    private ResultSet executeQuery(String query, String[] options) {
        try {
            PreparedStatement stmt = connection.prepareStatement(query);

            for (int i = 0; i < options.length; i++) {
                stmt.setString(i + 1, options[i]);
            }

            ResultSet rs = stmt.executeQuery();

            return rs;
        } catch (SQLException e) {
            System.err.println(e);
            e.printStackTrace();
        }

        return null;
    }

    public ArrayList<Map<String, Object>> getPokemonsData()
            throws SQLException {
        ArrayList<Map<String, Object>> pokemonsData = new ArrayList<>();
        String query = "SELECT * FROM pokemon ORDER BY name;";

        ResultSet rs = executeQuery(query);

        while (rs.next()) {
            Map<String, Object> line = new HashMap<>();
            line.put("name", rs.getString("name"));
            line.put("hp", rs.getInt("hp"));
            line.put("attack", rs.getInt("attack"));
            line.put("defense", rs.getInt("defense"));
            line.put("specialAttack", rs.getInt("specialAttack"));
            line.put("specialDefense", rs.getInt("specialDefense"));
            line.put("speed", rs.getInt("speed"));

            pokemonsData.add(line);
        }
        rs.close();

        return pokemonsData;
    }

    public ArrayList<Map<String, Object>> getMovesData()
            throws SQLException {
        ArrayList<Map<String, Object>> movesData = new ArrayList<>();
        String query = "SELECT move.*, " +
                "type.name AS typeName, " +
                "specialtype.name AS specialTypeName " +
                "FROM move " +
                "JOIN type ON move.idType = type.id " +
                "JOIN specialType ON move.idSpecialType = specialType.id;";
        ResultSet rs = executeQuery(query);

        while (rs.next()) {
            Map<String, Object> line = new HashMap<>();

            line.put("id", rs.getInt("id"));
            line.put("name", rs.getString("name"));
            line.put("power", rs.getInt("power"));
            line.put("accuracy", rs.getInt("accuracy"));
            line.put("powerPoint", rs.getInt("powerPoint"));
            line.put("typeName", rs.getString("typeName"));
            line.put("specialTypeName", rs.getString("specialTypeName"));

            movesData.add(line);
        }

        return movesData;
    }

    public ArrayList<String> getTypesName()
            throws SQLException {
        ArrayList<String> typesName = new ArrayList<>();
        String query = "SELECT name FROM type;";

        ResultSet rs = executeQuery(query);

        while (rs.next()) {
            typesName.add(rs.getString("Name"));
        }

        return typesName;
    }

    public ArrayList<String> getWeaknesses(String typeName)
            throws SQLException {
        ArrayList<String> weaknesses = new ArrayList<>();

        String query = "SELECT type.name FROM type " +
                "JOIN typeweakness ON typeweakness.idWeakness = type.id " +
                "WHERE typeweakness.idType = " +
                "(SELECT id FROM type WHERE name = ?);";
        String[] options = {typeName};

        ResultSet rs = executeQuery(query, options);

        while (rs.next()) {
            weaknesses.add(rs.getString("name"));
        }

        return weaknesses;
    }

    public ArrayList<String> getResistances(String typeName)
            throws SQLException {
        ArrayList<String> resistances = new ArrayList<>();

        String query = "SELECT type.`name` FROM type " +
                "JOIN typeresistance ON typeresistance.idResistance = type.id " +
                "WHERE typeresistance.idType = " +
                "(SELECT id FROM type WHERE name = ?);";
        String[] options = {typeName};

        ResultSet rs = executeQuery(query, options);

        while (rs.next()) {
            resistances.add(rs.getString("name"));
        }

        return resistances;
    }

    public ArrayList<String> getImmunities(String typeName)
            throws SQLException {
        ArrayList<String> immunities = new ArrayList<>();

        String query = "SELECT type.name FROM type " +
                "JOIN typeImmune ON typeImmune.idImmune = type.id " +
                "WHERE typeImmune.idType = " +
                "(SELECT id FROM type WHERE name = ?);";
        String[] options = {typeName};

        ResultSet rs = executeQuery(query, options);

        while (rs.next()) {
            immunities.add(rs.getString("name"));
        }

        return immunities;
    }

    public ArrayList<String> getMovesFromPokemon(String pokemonName)
            throws SQLException
    {
        ArrayList<String> moves = new ArrayList<>();
        String query = "SELECT move.name FROM move " +
                "JOIN pokemonmove ON pokemonmove.idMove = move.id " +
                "WHERE pokemonmove.idPokemon = " +
                "(SELECT id FROM pokemon WHERE name = ?);";

        String[] options = {pokemonName};
        ResultSet rs = executeQuery(query, options);

        while (rs.next()) {
            moves.add(rs.getString("name"));
        }

        return moves;
    }

    public ArrayList<String> getTypesFromPokemon(String pokemonName)
            throws SQLException
    {
        ArrayList<String> types = new ArrayList<>();
        String query = "SELECT type.name FROM type " +
                "JOIN pokemontype ON pokemontype.idType = type.id " +
                "WHERE pokemontype.idPokemon = " +
                "(SELECT id FROM pokemon WHERE name = ?);";

        String[] options = {pokemonName};
        ResultSet rs = executeQuery(query, options);

        while (rs.next()) {
            types.add(rs.getString("name"));
        }

        return types;
    }

    public void close() {
        try {
            connection.close();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public Map<String, Object>[] getObjetsData() {
        return null;
    }
}

