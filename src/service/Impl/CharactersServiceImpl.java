package service.Impl;

import database.Database;
import enums.KeyCharacter;
import model.Characters;
import model.Product;
import service.CharactersService;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class CharactersServiceImpl implements CharactersService {
    @Override
    public List<Characters> filterByCharacter(KeyCharacter keyCharacter) {
        List<Characters> keyCharacterList = new ArrayList<>();

        for (Product product : Database.products) {
            for (Characters characters : product.getCharacter()) {
                if (characters.getTap().containsKey(keyCharacter)) {
                    keyCharacterList.add(characters);
                }
            }
        }
        return keyCharacterList;
    }


    @Override
    public List<Characters> sortByCharacter() {
        List <Characters> allCharacters = new ArrayList<>();
        for (Product product : Database.products){
            allCharacters.addAll(product.getCharacter());
        }
        allCharacters.sort((c1, c2) -> c1.getId().compareTo(c2.getId()));
        return allCharacters;
    }

    @Override
    public Map<KeyCharacter, Product> deleteCharacterByKeyName(KeyCharacter keyCharacter) {
        Map<KeyCharacter, Product> deleted = new HashMap<>();
        for (Product product : Database.products){
            for (Characters characters : product.getCharacter()){
                if (characters.getTap().containsKey(keyCharacter)){
                    characters.getTap().remove(keyCharacter);
                    deleted.put(keyCharacter, product);
                }
            }
        }
        return deleted;
    }

    @Override
    public int deleteAllCharacters(Long id) {
        for (Product product : Database.products) {
            if (product.getId().equals(id)) {
                int size = product.getCharacter().size();
                product.getCharacter();
                return size;
            }
        }
        throw new RuntimeException("Product not found with id: " + id);
    }
}
