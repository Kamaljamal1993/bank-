package az.orient.bank.service.impl;

import az.orient.bank.dto.response.RespAccount;
import az.orient.bank.dto.response.RespCustomer;
import az.orient.bank.dto.response.RespStatus;
import az.orient.bank.dto.response.Response;
import az.orient.bank.entity.Account;
import az.orient.bank.entity.Customer;
import az.orient.bank.enums.EnumStatus;
import az.orient.bank.exception.BankException;
import az.orient.bank.exception.ExceptionConstants;
import az.orient.bank.repository.AccountRepository;
import az.orient.bank.repository.CustomerRepository;
import az.orient.bank.service.AccountService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AccountServiceImpl implements AccountService {

    private final CustomerServiceImpl customerService;
    private final AccountRepository accountRepository;
    private final CustomerRepository customerRepository;

    @Override
    public Response<List<RespAccount>> accountList(Long customerId) {
        Response<List<RespAccount>> response = new Response<>();
        try {
            Customer customer = customerRepository.findCustomerByIdAndActive(customerId, EnumStatus.ACTIVE.getValue());
            if (customer == null) {
                throw new BankException(ExceptionConstants.CUSTOMER_NOT_FOUND, "Customer not found");
            }
            List<Account> accountList = accountRepository.findAllByCustomerAndActive(customer, EnumStatus.ACTIVE.getValue());
            if (accountList.isEmpty()) {
                throw new BankException(ExceptionConstants.ACCOUNT_NOT_FOUND, "Account not found");
            }
            Iterator<Account> iterator = accountList.iterator();
            List<RespAccount> respAccountList = new ArrayList<>();
            while (iterator.hasNext()) {
                Account account = iterator.next();
                RespAccount respAccount = convert(account);
                respAccountList.add(respAccount);
            }
            response.setStatus(RespStatus.success());
            response.setT(respAccountList);
        } catch (BankException e) {
            e.printStackTrace();
            response.setStatus(new RespStatus(e.getCode(), e.getMessage()));
        } catch (Exception ex) {
            ex.printStackTrace();
            response.setStatus(new RespStatus(ExceptionConstants.INTERNAL_EXCEPTION, "Internal exception"));
        }

        return response;
    }


    private RespAccount convert(Account account) {
        return RespAccount.builder()
                .accountNo(account.getAccountNo())
                .iban(account.getIban())
                .currency(account.getCurrency())
                .balance(account.getBalance())
                .accountDate(account.getCreatedDate())
                .respCustomer(customerService.convert(account.getCustomer()))
                .build();

    }
}
