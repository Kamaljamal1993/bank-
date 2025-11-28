package az.orient.bank.controller;

import az.orient.bank.dto.response.RespAccount;
import az.orient.bank.dto.response.Response;
import az.orient.bank.service.AccountService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/account")
@RequiredArgsConstructor
public class AccountController {

    private final AccountService accountService;


    @GetMapping("/list")
    public Response<List<RespAccount>> accountList(@RequestParam("customerId") Long customerId) {
        return accountService.accountList(customerId);
    }


}
