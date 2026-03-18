package com.lists;

import com.DB;
import com.models.Type;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;

public class Types {
    private final HashMap<String, Type> list;

    public Types() {
        DB db = new DB();
        list = new HashMap<>();

        try {
            ArrayList<String> typesName = db.getTypesName();

            for (String typeName : typesName) {
                list.put(typeName, new Type(
                        typeName,
                        db.getWeaknesses(typeName),
                        db.getResistances(typeName),
                        db.getImmunities(typeName)
                ));
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        db.close();
    }

    public Type findByName(String name) {
        return list.get(name);
    }

    @Override
    public String toString() {
        String result = "";

        for (Type type : list.values()) {
            result += type.toString() + "\n";
        }

        return result;
    }
}
