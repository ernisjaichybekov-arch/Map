package model;

import enums.KeyCharacter;

import java.util.List;
import java.util.Map;

public class Characters {
    private Long id;
    private Map<KeyCharacter, List<String>> tap;

    public Characters(){}

    public Characters(Long id, Map<KeyCharacter, List<String>> tap) {
        this.id = id;
        this.tap = tap;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Map<KeyCharacter, List<String>> getTap() {
        return tap;
    }

    public void setTap(Map<KeyCharacter, List<String>> tap) {
        this.tap = tap;
    }

    @Override
    public String toString() {
        return "Characters{" +
                "id=" + id +
                ", tap=" + tap +
                '}';
    }
}
