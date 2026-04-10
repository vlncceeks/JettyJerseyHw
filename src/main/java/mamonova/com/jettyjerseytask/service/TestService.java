package mamonova.com.jettyjerseytask.service;

import mamonova.com.jettyjerseytask.repository.InMemoryRepository;

import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

public class TestService {
    private final InMemoryRepository repo;
    private final AtomicInteger counter = new AtomicInteger(0);
    public TestService() {
        this.repo = new InMemoryRepository();
    }

    public String add(String value) {
        int id = counter.incrementAndGet();
        try {
            repo.save(id, value);
            return value + " added";
        } catch (Exception e) {
            counter.decrementAndGet();
            return value + " has already been added";
        }
    }
    public String getAll() {
        List<String> values = repo.findAll();
        if (values.isEmpty()) return "Empty storage";
        return "Values: " + values.stream().collect(Collectors.joining(", "));
    }

    public String get(int id) {
        Optional<String> result = repo.find(id);
        return result.isPresent() ? "Value: " + result.get() : "Value with this ID does not exist";
    }
}
