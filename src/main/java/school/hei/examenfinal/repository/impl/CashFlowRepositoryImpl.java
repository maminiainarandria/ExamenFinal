package school.hei.examenfinal.repository.impl;

import org.springframework.stereotype.Repository;
import school.hei.examenfinal.model.CashFlow;
import school.hei.examenfinal.repository.CashFlowRepository;

import java.math.BigDecimal;
import java.util.List;

@Repository
public class CashFlowRepositoryImpl implements CashFlowRepository {


    @Override
    public List<CashFlow> findAll() {
        return List.of();
    }


    @Override
    public List<CashFlow> findByType(String type) {
        return List.of();
    }


    @Override
    public List<CashFlow> findByUserId(String userId) {
        return List.of();
    }


    @Override
    public BigDecimal calculateBalance() {
        return BigDecimal.ZERO;
    }
}