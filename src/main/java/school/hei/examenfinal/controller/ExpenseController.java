package school.hei.examenfinal.controller;


import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import school.hei.examenfinal.dto.ExpenseDto;
import school.hei.examenfinal.service.ExpenseService;


@RestController
@RequiredArgsConstructor
@RequestMapping("/expenses")
public class ExpenseController {


    private final ExpenseService expenseService;



    @PostMapping
    public ExpenseDto createExpense(
            @RequestBody ExpenseDto expenseDto
    ){

        return expenseService.createExpense(expenseDto);

    }

}