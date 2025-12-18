package repository;

import domain.DepositProduct;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class DepositRepository {

    private final List<DepositProduct> deposits = new ArrayList<>();

    public void add(DepositProduct deposit) {
        deposits.add(deposit);
    }

    public List<DepositProduct> findAll() {
        return new ArrayList<>(deposits);
    }

    public void sortByRate() {
        deposits.sort(Comparator.comparing(DepositProduct::getAnnualRate).reversed());
    }
}

