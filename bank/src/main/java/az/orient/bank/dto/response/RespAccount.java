package az.orient.bank.dto.response;

import lombok.Data;

import java.util.Date;

@Data
public class RespAccount {

    private Long id;
    private String accountNo;
    private String iban;
    private String currency;
    private Double balance;
    private Date accountDate;
    private RespCustomer respCustomer;
}
