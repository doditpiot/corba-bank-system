# Architecture notes

The application is split into two Java programs:

```txt
CORBA naming service
        |
        |-- Server program
        |       |-- MaBanque servant implementation
        |       |-- In-memory account storage
        |
        |-- Client program
                |-- Console menu
                |-- CORBA stub calls
```

The contract between the client and the server is defined in `idl/MaBanque.idl`.

The `MonModl` package contains Java classes generated from the IDL contract. They are kept in the repository so the project remains easy to inspect without regenerating the stubs.
