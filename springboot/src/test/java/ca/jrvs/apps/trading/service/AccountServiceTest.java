package ca.jrvs.apps.trading.service;

import ca.jrvs.apps.trading.model.Account;
import ca.jrvs.apps.trading.repository.AccountJpaRepository;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.junit.jupiter.api.extension.ExtendWith;

import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AccountServiceTest {

    @Mock
    private AccountJpaRepository accountRepo;

    @InjectMocks
    private AccountService accountService;

    @Test
    void testDeleteAccountByTraderId() {

        Account account = new Account();
        account.setId(1);
        account.setTraderId(10);
        account.setAmount(0);

        when(accountRepo.getAccountByTraderId(10))
                .thenReturn(account);

        accountService.deleteAccountByTraderId(10);

        verify(accountRepo).deleteById(1);
    }
}