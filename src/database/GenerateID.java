package database;

public class GenerateID {
    public static Long productId = 0L;
    public static Long charactersId = 0L;

    public static Long genProducts(){
        return ++productId;
    }
    public static Long genCharactersId(){
        return ++charactersId;
    }


}
