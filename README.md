# Java CORBA Banking Application

A Java client/server banking application built with CORBA. The project defines a remote banking interface with IDL, exposes the implementation from a server process, and uses a console client to call the remote methods.

The application supports account creation, authentication, account consultation, credit and debit operations, transfers between accounts, profile updates, transaction history and currency conversion.

## Project structure

```txt
.
├── client/
│   └── src/
│       ├── MonModl/        # CORBA client stubs generated from the IDL file
│       ├── service/        # Console client
│       └── jndi.properties
├── server/
│   └── src/
│       ├── MonModl/        # CORBA server skeletons generated from the IDL file
│       ├── metier/         # Account and account holder classes
│       ├── test/           # Server and servant implementation
│       └── jndi.properties
├── idl/
│   └── MaBanque.idl        # Remote banking contract
├── scripts/
│   ├── windows/
│   └── linux/
└── docs/
```

## CORBA interface

The remote contract is defined in `idl/MaBanque.idl`.

Main operations:

- create an account
- connect to an account
- credit an account
- debit an account
- transfer money between accounts
- consult account information
- update address, phone number, username and password
- read transaction history
- delete an account
- convert currency values

## Requirements

Use **JDK 8**.

The project uses the old Java CORBA APIs from `org.omg.CORBA` and the JDK naming service tools. These APIs and tools were removed from newer Java versions, so Java 11, 17 or 21 will not run this project without adding an external CORBA implementation.

Check your Java version:

```bash
java -version
javac -version
```

Expected major version:

```txt
1.8.x
```

## How it works

The system has three running parts:

```txt
CORBA naming service on port 900
        |
        |-- server publishes the MaBanque remote object
        |
        |-- client looks up the remote object and calls banking methods
```

Both the client and server use:

```txt
java.naming.provider.url=iiop://localhost:900
```

This means the examples run with the naming service, server and client on the same machine. To run the client from another machine, change `localhost` in `client/src/jndi.properties` and in the lookup URL inside `client/src/service/Client.java` to the server machine IP address.

## Run on Windows

Open three terminals from the project root.

### 1. Start the CORBA naming service

```bat
scripts\windows\start-naming-service.bat
```

### 2. Build and run the server

```bat
scripts\windows\build-server.bat
scripts\windows\run-server.bat
```

### 3. Build and run the client

```bat
scripts\windows\build-client.bat
scripts\windows\run-client.bat
```

## Run on Linux/macOS with JDK 8

Open three terminals from the project root.

### 1. Start the CORBA naming service

```bash
./scripts/linux/start-naming-service.sh
```

### 2. Build and run the server

```bash
./scripts/linux/build-server.sh
./scripts/linux/run-server.sh
```

### 3. Build and run the client

```bash
./scripts/linux/build-client.sh
./scripts/linux/run-client.sh
```

## Client menu

The console client provides menus for:

```txt
1. Create an account
2. Log in
3. Convert a currency amount
4. Make a transfer
5. Quit
```

After login, the user can consult the account, update account information, transfer money, read the history, delete the account or disconnect.

## Notes

The project is kept close to the original CORBA implementation. It is useful for showing IDL-based service contracts, generated stubs/skeletons, remote method calls and a simple distributed client/server flow in Java.

Account data is stored in memory on the server side, so data is lost when the server process stops.

## Repository description

```txt
Java CORBA client/server banking application with an IDL interface, remote account operations, transaction history and a console client.
```

Suggested GitHub topics:

```txt
java
corba
client-server
distributed-systems
idl
banking
console-application
```
