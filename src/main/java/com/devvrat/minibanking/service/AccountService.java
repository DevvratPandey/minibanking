package com.devvrat.minibanking.service;

import com.devvrat.minibanking.dto.CreateAccountRequest;
import com.devvrat.minibanking.exception.AccountNotFoundException;
import com.devvrat.minibanking.model.Account;
import org.springframework.stereotype.Service;
import java.util.HashMap;
import java.util.Map;

@Service
public class AccountService {
    private Map<Long, Account> accountHashMap = new HashMap<>();
    private long nextId = 1;

    public Account create(CreateAccountRequest request) {
        // 1. take the current id, then move the counter up by one
        Long id = this.nextId;
        this.nextId ++;

        // 2. build an Account using: the id, the holder name from the request,
        //    and the initial deposit from the request as the starting balance
        Account account = new Account(id, request.holderName(), request.initialDeposit());

        // 3. store it in the map, with the id as the key
        accountHashMap.put(id, account);

        // 4. give it back to the caller
        return account;
    }

    public Account getById(Long id) {
        if (accountHashMap.containsKey(id)){
            return accountHashMap.get(id);
        }
        throw new AccountNotFoundException(id);

    }


}
