# Banking Core
The core banking application that supports the creation of consumer and commercial accounts, 
as well as the ability to perform credit/debit transactions on those accounts.

## Key Design Considerations
1. Use ConcurrentHashMap (CHM) in the bank to store accounts by account number for $O(1)$ time complexity for put and lookup operations.
2. Use ReentrantLock (RL) for each account to ensure thread-safe operations on individual accounts without locking the entire CHM.
