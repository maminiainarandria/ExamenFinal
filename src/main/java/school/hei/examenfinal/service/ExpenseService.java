package school.hei.examenfinal.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import school.hei.examenfinal.dto.ExpenseDto;
import school.hei.examenfinal.model.Expense;
import school.hei.examenfinal.repository.ExpenseRepository;

import java.time.Instant;
import java.util.UUID;


@Service
@RequiredArgsConstructor
public class ExpenseService {


    private final ExpenseRepository expenseRepository;



    public ExpenseDto createExpense(ExpenseDto dto) {


        Expense expense = Expense.builder()
                .id(UUID.randomUUID().toString())
                .createdAt(Instant.now())
                .amount(dto.getAmount())
                .reason(dto.getReason())
                .frequency(dto.getFrequency())
                .build();



        Expense saved =
                expenseRepository.save(expense);



        return new ExpenseDto(
                saved.getId(),
                saved.getCreatedAt(),
                saved.getAmount(),
                saved.getReason(),
                saved.getFrequency()
        );

    }

}