# Sprint 1 Architecture / Domain Diagram

```text
Browser
  |
  v
AuthController ----> UserRepository ----> User ----> SQLite
  |
  +----> register.html / login.html

Browser
  |
  v
ItemController ----> ItemRepository ----> Item ----> SQLite
  |
  +----> items.html / report-item.html
```

## Important modeling decision
`Finder` is not a separate account class. A finder is a normal `User` associated with an `Item`. The same student may act as a finder in one workflow and a claimant later.
