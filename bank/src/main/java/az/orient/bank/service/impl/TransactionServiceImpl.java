package az.orient.bank.service.impl;

import az.orient.bank.dto.request.ReqTransaction;
import az.orient.bank.dto.response.RespStatus;
import az.orient.bank.dto.response.RespTransaction;
import az.orient.bank.dto.response.Response;
import az.orient.bank.entity.Account;
import az.orient.bank.entity.Customer;
import az.orient.bank.entity.Transaction;
import az.orient.bank.enums.EnumStatus;
import az.orient.bank.exception.BankException;
import az.orient.bank.exception.ExceptionConstants;
import az.orient.bank.repository.AccountRepository;
import az.orient.bank.repository.CustomerRepository;
import az.orient.bank.repository.TransactionRepository;
import az.orient.bank.service.AccountService;
import az.orient.bank.service.TransactionService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import javax.swing.text.DateFormatter;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;

@Service
@RequiredArgsConstructor
public class TransactionServiceImpl implements TransactionService {

    private final AccountRepository accountRepository;
    private final CustomerRepository customerRepository;
    private final AccountService accountService;
    private final AccountServiceImpl accountServiceImpl;
    private final TransactionRepository transactionRepository;


    @Override
    public Response createTransaction(ReqTransaction reqTransaction) {
        Response response = new Response();
        try {
            Long accountId = reqTransaction.getDtAccountId();
            Account account = accountRepository.findAccountByIdAndActive(accountId, EnumStatus.ACTIVE.getValue());
            if (account == null) {
                throw new BankException(ExceptionConstants.ACCOUNT_NOT_FOUND, "Account not found");
            }
            Long customerId = reqTransaction.getCustomerId();
            Customer customer = customerRepository.findCustomerByIdAndActive(customerId, EnumStatus.ACTIVE.getValue());
            if (customer == null) {
                throw new BankException(ExceptionConstants.CUSTOMER_NOT_FOUND, "Customer not found");
            }
            if (reqTransaction.getAmount() > account.getBalance()) {
                throw new BankException(ExceptionConstants.NOT_ENOUGH_BALANCE, "Not enough balance ");
            }
            account.setBalance(account.getBalance() - reqTransaction.getAmount());
            accountRepository.save(account);

            Transaction transaction = Transaction.builder()
                    .id(reqTransaction.getId())
                    .amount(reqTransaction.getAmount())
                    .crAccount(reqTransaction.getCrAccount())
                    .currency(reqTransaction.getCurrency())
                    .status(reqTransaction.getStatus())
                    .customer(customer)
                    .dtAccount(account)
                    .trDate(new Date())
                    .build();
            transactionRepository.save(transaction);

            RespTransaction respTransaction = fillTransaction(transaction);
            response.setT(respTransaction);
            response.setStatus(RespStatus.success());
        } catch (BankException e) {
            e.printStackTrace();
            response.setStatus(new RespStatus(e.getCode(), e.getMessage()));
        } catch (Exception ex) {
            ex.printStackTrace();
            response.setStatus(new RespStatus(ExceptionConstants.INTERNAL_EXCEPTION, "Internal exception"));
        }

        return response;
    }

    public RespTransaction fillTransaction(Transaction transaction) {

        DateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
        return RespTransaction.builder()
                .id(transaction.getId())
                .amount(transaction.getAmount())
                .crAccount(transaction.getCrAccount())
                .currency(transaction.getCurrency())
                .status(transaction.getStatus())
                .createDate(transaction.getTrDate() != null ? dateFormat.format(transaction.getTrDate()) : null)
                .customer(transaction.getCustomer())
                .dtAccount(transaction.getDtAccount())
                .build();
    }
}
