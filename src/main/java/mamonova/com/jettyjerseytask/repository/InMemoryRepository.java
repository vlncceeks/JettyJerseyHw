package mamonova.com.jettyjerseytask.repository;

import jakarta.validation.constraints.Max;

import java.util.HashMap;
import java.util.List;
import java.util.Optional;

public class InMemoryRepository {
    private final HashMap<Integer, String> storage;
    public InMemoryRepository() {
        storage = new HashMap<>();
    }

    public void save(int id, String name) throws Exception {
        if (storage.containsValue(name)) {
            throw new CloneNotSupportedException("This text already exists");
        }
        storage.put(id, name);
    }

    public Optional<String> find(int id) {
        return Optional.ofNullable(storage.get(id));
    }

    public List<String> findAll() {
        return storage.entrySet().stream().map(entry -> entry.getValue()).toList();
    }
}
