package mamonova.com.jettyjerseytask.repository;

import java.util.Collections;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

public class InMemoryRepository {
    private final ConcurrentHashMap<Integer, String> storage;
    public InMemoryRepository() {
        storage = new ConcurrentHashMap<>();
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

    public Map<Integer, String> findAll() {
        return Collections.unmodifiableMap(storage);
    }
}
