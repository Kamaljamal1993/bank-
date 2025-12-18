package az.orient.bank.controller;

import az.orient.bank.dto.request.ReqTransaction;
import az.orient.bank.dto.response.Response;
import az.orient.bank.entity.Transaction;
import az.orient.bank.repository.TransactionRepository;
import az.orient.bank.service.TransactionService;
import az.orient.bank.util.Utility;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/transaction")
@RequiredArgsConstructor
public class TransactionController {

    private final TransactionService transactionService;



    @PostMapping("/create")
    public Response createTransaction(@RequestBody ReqTransaction reqTransaction) {
        return transactionService.createTransaction(reqTransaction);
    }
//
//    @PostMapping("/currency")
//    public String getCurrency(@RequestBody Map<String,String> body) {
//        String url = body.get("url");
//        return Utility.sendGet(url);
//    }


}
