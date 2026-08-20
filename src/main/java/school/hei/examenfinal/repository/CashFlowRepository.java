package school.hei.examenfinal.repository;

import school.hei.examenfinal.model.CashFlow;

import java.math.BigDecimal;
import java.util.List;

public interface CashFlowRepository {


    List<CashFlow> findAll();


    List<CashFlow> findByType(String type);


    List<CashFlow> findByUserId(String userId);


    BigDecimal calculateBalance();

}