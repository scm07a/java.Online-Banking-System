# Code Review Report — Online Banking System

**Reviewed:** 2026-12-15  
**Scope:** Java sources under `src/main/java`, Maven configuration, project documentation, and the `save.data` resource.

## Summary

`mvn clean verify` succeeds with JDK 25 and compiles all nine Java source files. No Java compile or type errors were found. The project has no test sources, so this build does not verify the interactive banking flows.

The `Account` interface and inheritance structure are wired together: `Customer` stores and returns `Account` values, while `CheckingAccount` and `SavingsAccount` extend `AbstractAccount` and implement `Account`.

## Findings

### High — `NaN` can corrupt an account balance

The banking service parses amounts as `double`, and the account classes compare them against limits without checking that the value is finite. `Double.parseDouble("NaN")` succeeds; comparisons with `NaN` are false, so the amount can reach `setBalance`. That makes the account balance and the customer's total balance `NaN`.

References: [BankingService.java](src/main/java/BankingService.java#L87), [CheckingAccount.java](src/main/java/accounts/CheckingAccount.java#L15), [SavingsAccount.java](src/main/java/accounts/SavingsAccount.java#L16), [AbstractAccount.java](src/main/java/accounts/AbstractAccount.java#L24).

**Suggested fix:** reject non-finite amounts with `Double.isFinite(val)` in both account operations. For exact currency arithmetic, consider storing minor units as integers or using `BigDecimal`.

### Medium — rejected transactions can still be reported as successful

`deposit` and `withdraw` return `void`. The account classes print validation errors and return when a transaction is rejected, but `BankingService` prints a success message immediately after the call regardless. Successful transactions also print a success message inside the account class, so they are reported twice.

References: [BankingService.java](src/main/java/BankingService.java#L92), [BankingService.java](src/main/java/BankingService.java#L175), [CheckingAccount.java](src/main/java/accounts/CheckingAccount.java#L33), [SavingsAccount.java](src/main/java/accounts/SavingsAccount.java#L34).

**Suggested fix:** make the operation return a success result (or a transaction result type), and let one layer display the success message.

### Medium — unsupported menu choices end the operation silently

The account-type switches in deposit and withdrawal have no `default` case. An unsupported choice reaches the break after the switch and exits the operation without an error message. `createAccount` prints an invalid-choice message but also exits instead of asking again.

References: [BankingService.java](src/main/java/BankingService.java#L67), [BankingService.java](src/main/java/BankingService.java#L150), [BankingService.java](src/main/java/BankingService.java#L29).

**Suggested fix:** add a `default` branch and continue the selection loop.

### Medium — account lookup failures unexpectedly return to the main menu

When an account ID does not belong to the selected customer, or the account type does not match the chosen operation, several branches return from the service method. This exits the deposit or withdrawal flow instead of allowing the user to retry. The behavior is inconsistent with invalid numeric input, which does retry.

References: [BankingService.java](src/main/java/BankingService.java#L76), [BankingService.java](src/main/java/BankingService.java#L82), [BankingService.java](src/main/java/BankingService.java#L159), [BankingService.java](src/main/java/BankingService.java#L165).

**Suggested fix:** continue the operation loop after displaying the lookup or type error.

### Medium — `double` can round monetary values

Balances, amounts, and transaction records use `double`. Decimal currency values cannot always be represented exactly, so repeated deposits and withdrawals can accumulate rounding differences.

References: [AbstractAccount.java](src/main/java/accounts/AbstractAccount.java#L6), [Account.java](src/main/java/accounts/Account.java#L6), [Transaction.java](src/main/java/accounts/Transaction.java#L7).

**Suggested fix:** use integer minor units or `BigDecimal` for balances and transaction amounts.

### Low — transaction history is exposed as a mutable collection

`getTransactions()` returns the internal `Vector` directly. Any caller can add, remove, or clear transaction records, bypassing the account's transaction logic.

References: [Account.java](src/main/java/accounts/Account.java#L8), [AbstractAccount.java](src/main/java/accounts/AbstractAccount.java#L20).

**Suggested fix:** expose a read-only `List<Transaction>` or return an immutable copy.

### Low — README describes the previous account design

`README.md` still describes `Account` as an abstract base class and says the concrete accounts extend it. The code now defines `Account` as an interface and uses `AbstractAccount` for shared state.

Reference: [README.md](README.md#L93).

**Suggested fix:** update the OOP design section to describe the interface and base class.

## Other notes

- `CheckingAccount` and `SavingsAccount` each have a `count` field that is incremented once and never read; it can be removed.
- Customer and account lookups use binary search. They currently work because IDs increase and new items are appended. Reordering or removing entries would break that assumption.
- Customer, account, and transaction data exist only in memory; the empty `save.data` resource is not used. The README already documents that data resets when the program exits.
- The account classes call console utilities directly, which makes the model operations block for input and harder to reuse outside the console application.

## Verification

- Command: `mvn clean verify`
- Result: `BUILD SUCCESS`
- Compiled: 9 Java source files with release 25
- Automated tests: none present
