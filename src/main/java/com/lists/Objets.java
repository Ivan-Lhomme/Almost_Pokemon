package com.lists;

import com.DB;
import com.models.IEffect;
import com.models.pokemonItem;
import com.object.Leftovers;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class Objets {
    private final HashMap<String, pokemonItem> list;
    private final ArrayList<pokemonItem> listSort;

    public Objets(Objets objets) {
        list = new HashMap<>(objets.getList());
        listSort = new ArrayList<>(objets.getItems());
    }

    public Objets() {
        DB db = new DB();
        list = new HashMap<>();
        listSort = new ArrayList<>();

        try {
            for (Map<String, Object> objetData : db.getObjetsData()) {
                String name = (String) objetData.get("name");
                String description = objetData.get("description") != null
                        ? (String) objetData.get("description") : "";
                IEffect effect = assignerEffet(name);
                pokemonItem newItem = new pokemonItem(
                        name, description, effect
                );
                list.put(name, newItem);
                listSort.add(newItem);
            }
        } finally {
            db.close();
        }
    }

    public HashMap<String, pokemonItem> getList() {
        return list;
    }

    public ArrayList<pokemonItem> getItems() {
        return listSort;
    }

    public pokemonItem getFirst() {
        return listSort.getFirst();
    }

    public pokemonItem findByName(String name) {
        return list.get(name);
    }

    public pokemonItem findByIndex(int index) {
        try {
            return listSort.get(index);
        } catch (IndexOutOfBoundsException e) {
            return null;
        }
    }

    public int size() {
        return list.size();
    }

    public boolean contain(pokemonItem selectedItem) {
        return list.get(selectedItem.getName()) != null;
    }

    public Objets copy() {
        return new Objets(this);
    }

    private IEffect assignerEffet(String objetName) {
        switch (objetName) {
            case "Leftovers":
                return new Leftovers();
            case "Quick Claw":
                return new com.object.Quick_Claw();
            case "Miracle Berry":
                return new com.object.Miracle_Berry();
            case "Focus Band":
                return new com.object.Focus_Band();
            default:
                return new com.status.NoEffect();
        }
    }
}