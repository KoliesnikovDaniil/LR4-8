package service;

import domain.DepositProduct;
import repository.DepositRepository;

import java.util.List;

public class DepositService {

    private final DepositRepository repository;

    public DepositService(DepositRepository repository) {
        this.repository = repository;
    }

    public void addDeposit(DepositProduct deposit) {
        repository.add(deposit);
    }

    public List<DepositProduct> getAll() {
        return repository.findAll();
    }

    public void sortByRate() {
        repository.sortByRate();
    }
}

