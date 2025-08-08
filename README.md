# Exception Hierarchy Example in Java

## Descriere
Aceasta aplicatie Java demonstreaza ierarhia de exceptii personalizate:
- Clasa `SuperExceptie` extinde `Exception`.
- Clasa `ExceptieMaiMica` extinde `SuperExceptie`.
- Metoda `a()` arunca `ExceptieMaiMica`.
- Metoda `b()` arunca `SuperExceptie`.
- Se trateaza corect fiecare exceptie in blocurile try-catch.

## Description
This Java application demonstrates a custom exception hierarchy:
- `SuperExceptie` class extends `Exception`.
- `ExceptieMaiMica` class extends `SuperExceptie`.
- Method `a()` throws `ExceptieMaiMica`.
- Method `b()` throws `SuperExceptie`.
- Each exception is properly caught in try-catch blocks.