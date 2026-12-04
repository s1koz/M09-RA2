# Preguntes teòriques — Activitat 06: Espera wait

## 1. Per què s'atura l'execució al cap d'un temps?
Perquè els fils que intenten reservar quan no hi ha places (`placesDisponibles == 0`) entren en `wait()` i es queden bloquejats fins que algú allibera una plaça amb `notifyAll()`. Si en un moment donat els fils amb reserva no cancel·len (o tots els fils que intenten reservar ja han ocupat totes les places), l'execució pot quedar pausada esperant una notificació.

---

## 2. Què passaria si la probabilitat fora de 70% (ferReserva) - 30% (cancel·lar)? I a l'inrevés?

### Codi modificat (`Assistent.java`)

```java
// Cas A: 70% ferReserva - 30% cancel·lar
if (rnd.nextInt(100) < 70) {
    esdeveniment.ferReserva(this);
} else {
    esdeveniment.cancelaReserva(this);
}

// Cas B: 30% ferReserva - 70% cancel·lar
if (rnd.nextInt(100) < 30) {
    esdeveniment.ferReserva(this);
} else {
    esdeveniment.cancelaReserva(this);
}
```

### Resultats

- **70% reserva / 30% cancel·lació:** Les places s'omplen molt ràpidament (`Places disponibles: 0`) i la majoria de fils es queden en espera (`wait()`). Quan s'allibera una plaça, s'ocupa de seguida.
  ```text
  Assistent-1 ha fet una reserva. Places disponibles: 4
  Assistent-3 ha fet una reserva. Places disponibles: 3
  ...
  Assistent-2 ha fet una reserva. Places disponibles: 0
  Assistent-1 ha cancel·lat una reserva. Places disponibles: 1
  Assistent-5 ha fet una reserva. Places disponibles: 0
  ```

- **30% reserva / 70% cancel·lació:** Gairebé sempre hi ha places lliures i es repeteixen molt els intents de cancel·lar reserves que no existeixen.
  ```text
  Assistent-2 ha fet una reserva. Places disponibles: 4
  Assistent-0 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 4
  Assistent-2 ha cancel·lat una reserva. Places disponibles: 5
  ```

---

## 3. Per què fa falta la llista i no valdria només una variable sencera?
Perquè cal identificar **quin assistent concret** té una reserva activa. Sense la llista, un assistent que no ha reservat podria cancel·lar la reserva d'un altre o incrementar les places disponibles de forma invàlida.