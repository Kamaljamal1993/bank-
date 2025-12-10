package az.orient.bank.controller;

import az.orient.bank.dto.request.ReqTransaction;
import az.orient.bank.dto.response.Response;
import az.orient.bank.entity.Transaction;
import az.orient.bank.repository.TransactionRepository;
import az.orient.bank.service.TransactionService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/transaction")
@RequiredArgsConstructor
public class TransactionController {

    private final TransactionService transactionService;


    @PostMapping("/create")
    public Response createTransaction(@RequestBody ReqTransaction reqTransaction) {
        return transactionService.createTransaction(reqTransaction);
    }


}
