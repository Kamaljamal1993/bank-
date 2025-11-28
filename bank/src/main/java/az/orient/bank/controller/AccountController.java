package az.orient.bank.controller;

import az.orient.bank.dto.response.RespAccount;
import az.orient.bank.dto.response.Response;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/account")
public class AccountController {


    @GetMapping("/list")
    public Response<List<RespAccount>> accountList(@RequestParam Long customerId) {
        return null;
    }


}
