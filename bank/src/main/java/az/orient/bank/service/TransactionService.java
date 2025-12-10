package az.orient.bank.service;

import az.orient.bank.dto.request.ReqTransaction;
import az.orient.bank.dto.response.Response;
import org.springframework.stereotype.Service;

@Service
public interface TransactionService {
    Response createTransaction(ReqTransaction reqTransaction);
}
