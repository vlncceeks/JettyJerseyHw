package mamonova.com.jettyjerseytask.service;

import mamonova.com.jettyjerseytask.dto.request.AddValueRequest;
import mamonova.com.jettyjerseytask.dto.response.ValueResponse;
import mamonova.com.jettyjerseytask.exception.ConflictException;
import mamonova.com.jettyjerseytask.exception.NotFoundException;
import mamonova.com.jettyjerseytask.repository.InMemoryRepository;

import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicInteger;

public class TestService {
    private final InMemoryRepository repo;
    private final AtomicInteger counter = new AtomicInteger(0);
    public TestService() {
        this.repo = new InMemoryRepository();
    }

    public ValueResponse add(AddValueRequest request) {
        int id = counter.incrementAndGet();
        String value = request.value();
        try {
            repo.save(id, value);
            return new ValueResponse(id, value);
        } catch (Exception e) {
            counter.decrementAndGet();
            throw new ConflictException(value + " has already been added");
        }
    }

    public List<ValueResponse> getAll() {
        return repo.findAll().entrySet().stream()
                .map(entry -> new ValueResponse(entry.getKey(), entry.getValue()))
                .toList();
    }

    public ValueResponse get(int id) {
        Optional<String> result = repo.find(id);
        if (result.isPresent()) return new ValueResponse(id, result.get());
        throw new NotFoundException("Value with this ID does not exist");
    }
}
