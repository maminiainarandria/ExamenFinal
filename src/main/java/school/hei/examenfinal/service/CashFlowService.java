package school.hei.examenfinal.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import school.hei.examenfinal.dto.CashFlowDto;
import school.hei.examenfinal.model.CashFlow;
import school.hei.examenfinal.repository.CashFlowRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CashFlowService {


    private final CashFlowRepository cashFlowRepository;


    public List<CashFlowDto> findAll(String type) {


        List<CashFlow> cashFlows;


        if (type == null || type.isEmpty()) {

            cashFlows = cashFlowRepository.findAll();

        } else {

            cashFlows = cashFlowRepository.findByType(type);

        }


        return cashFlows.stream()
                .map(this::toDto)
                .toList();
    }



    public List<CashFlowDto> findByUserId(String userId) {


        return cashFlowRepository.findByUserId(userId)
                .stream()
                .map(this::toDto)
                .toList();

    }



    private CashFlowDto toDto(CashFlow cashFlow) {


        return new CashFlowDto(
                cashFlow.getId(),
                cashFlow.getCreatedAt(),
                cashFlow.getAmount()
        );

    }

}
