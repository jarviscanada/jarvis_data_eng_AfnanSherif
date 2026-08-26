package ca.jrvs.apps.trading.repository;

import ca.jrvs.apps.trading.model.Account;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AccountJpaRepository extends JpaRepository<Account, Integer> {
    Account getAccountByTraderId(Integer traderId);
}