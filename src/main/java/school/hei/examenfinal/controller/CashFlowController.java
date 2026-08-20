package school.hei.examenfinal.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import school.hei.examenfinal.dto.CashFlowDto;
import school.hei.examenfinal.service.CashFlowService;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping
public class CashFlowController {


    private final CashFlowService cashFlowService;


    @GetMapping("/cash-flows")
    public List<CashFlowDto> getCashFlows(
            @RequestParam(required = false) String type
    ) {

        return cashFlowService.findAll(type);
    }



    @GetMapping("/users/{id}/cash-flows")
    public List<CashFlowDto> getUserCashFlows(
            @PathVariable String id
    ) {

        return cashFlowService.findByUserId(id);
    }
    @GetMapping("/balance")
    public BigDecimal getBalance(){

        return cashFlowService.getBalance();

    }

}