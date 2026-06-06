# Nominativi

Programma Java che conta quante volte un nome specifico appare all'interno di una lista inserita dall'utente. La lista viene inserita nome per nome e termina quando si scrive `fine`.

## Come funziona

L'utente specifica prima il nome da cercare, poi inserisce una lista di nomi uno alla volta. Quando scrive `fine`, il programma conta e mostra quante volte il nome cercato è apparso nella lista.

## Esempio di output

```
Inserisci nome da cercare: alessio
=== Inserisci lista di nomi ('fine per terminare') ===
Inserisci nome: mario
Inserisci nome: alessio
Inserisci nome: alessio
Inserisci nome: matteo
Inserisci nome: mario
Inserisci nome: fine
Il nome alessio compare 2 volte
```

## Tecnologie

- Java

## Come eseguire

```bash
javac nominativi.java
java nominativi
```

## Note

Progetto scolastico realizzato durante il primo anno del triennio presso ITIS, indirizzo Informatica.
