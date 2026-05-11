# Testare Unitară în Java - Calculator Taxa Livrare

## Descriere proiect

Acest proiect a fost realizat pentru disciplina Testarea Sistemelor Software.

Aplicația implementează o clasă Java care calculează taxa de livrare în funcție de:
- distanță,
- greutatea coletului,
- tipul clientului (premium sau standard).

Pentru verificarea corectitudinii aplicației au fost implementate teste unitare folosind framework-ul JUnit 5.


# Tehnologii utilizate

- Java 21
- Maven
- JUnit 5
- Visual Studio Code
- GitHub



# Configurație hardware și software

## Hardware
- MacBook Pro Apple Silicon

## Software
- macOS
- Java 21
- Apache Maven 3.9
- Visual Studio Code

Nu a fost utilizată mașină virtuală.


# Descrierea clasei testate

Clasa `CalculatorTaxaLivrare` calculează taxa de livrare după următoarele reguli:

- taxa minimă este 10 lei;
- pentru distanțe mai mari de 10 km se adaugă 1.5 lei/km;
- pentru greutăți mai mari de 5 kg se adaugă 2 lei/kg;
- clienții premium primesc reducere de 20%.



# Strategii de testare utilizate

## 1. Clase de echivalență

Au fost testate:
- valori valide;
- valori invalide;
- clienți premium;
- clienți standard.

Exemple:
- distanță normală;
- greutate mare;
- client premium.



## 2. Analiza valorilor de frontieră


Scopul acestor teste este verificarea comportamentului aplicației la limitele condițiilor.



## 3. Testarea excepțiilor

Au fost verificate cazurile:
- distanță egală cu 0;
- greutate egală cu 0.

În aceste situații aplicația aruncă `IllegalArgumentException`.


# Exemple de teste

```java
@Test
public void taxaPentruClientPremium() {
    CalculatorTaxaLivrare calculator = new CalculatorTaxaLivrare();

    double rezultat = calculator.calculeazaTaxa(5, 2, true);

    assertEquals(8, rezultat, 0.001);
}
```

---

# Rezultatele testelor

Toate testele au fost executate cu succes folosind Maven.

Comanda utilizată:

```bash
mvn clean test
```

Rezultat:
- Tests run: 13
- Failures: 0
- Errors: 0
- BUILD SUCCESS

---

# Utilizarea inteligenței artificiale

În realizarea proiectului a fost utilizat ChatGPT pentru:
- generarea unor exemple de teste;
- explicații privind JUnit și Maven;
- verificarea logicii aplicației;
- sugestii pentru îmbunătățirea suitei de teste.

Testele generate automat au fost analizate și adaptate manual pentru aplicația implementată.



# Comparație între testele realizate manual și cele generate cu AI

| Teste realizate manual                  |     Teste generate cu AI |

| Au fost adaptate exact pentru aplicație | Au avut nevoie de modificări |
| Sunt mai ușor de înțeles | Unele variante au fost prea generale |
| Verifică cazurile importante alese manual | Au propus și alte idei de teste |
| Necesită mai mult timp | Se generează rapid |



# Referințe bibliografice

[1] JUnit 5 User Guide, https://junit.org/junit5/docs/current/user-guide/, accesat în mai 2026

[2] Apache Maven Project Documentation, https://maven.apache.org/guides/, accesat în mai 2026

[3] Oracle Java Documentation, https://docs.oracle.com/en/java/, accesat în mai 2026

[4] draw.io, https://app.diagrams.net/, utilizat pentru realizarea diagramei UML, accesat în mai 2026

# Capturi de ecran

## Rulare aplicație

![Rulare aplicatie](images/rulare_aplicatie.png)

## Rulare teste

![Rulare teste](images/teste.png)

## Diagramă UML

![Diagrama UML](images/diagrama.png)