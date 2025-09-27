package service;

import enums.KeyCharacter;
import model.Characters;
import model.Product;

import java.util.List;
import java.util.Map;

public interface CharactersService {
    List<Characters> filterByCharacter(KeyCharacter keyCharacter);
    List<Characters> sortByCharacter();
    Map<KeyCharacter, Product> deleteCharacterByKeyName(KeyCharacter keyCharacter);
    int deleteAllCharacters(Long productId);
}
