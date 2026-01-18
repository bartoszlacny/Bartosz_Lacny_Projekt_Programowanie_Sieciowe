# Dokumentacja Projektu Programowanie sieciowe


---


- Autor: Bartosz Łacny
- Projekt był robiony na ocenę 4.0


---


## 1. Opis Projektu
Aplikacja typu REST API służąca do zarządzania osobistym portfelem walutowym. System umożliwia prowadzenie ewidencji posiadanych walut oraz automatyczne przeliczanie ich wartości na Polskie Złote (PLN). Kluczowym elementem projektu jest integracja z zewnętrznym API Narodowego Banku Polskiego (NBP), co pozwala na pobieranie rzeczywistych, średnich kursów walut w czasie rzeczywistym. Aplikacja udostępnia interfejs Swagger UI do testowania endpointów oraz konsolę bazy H2.

## 2. Wymagania systemowe
Aby poprawnie uruchomić projekt, środowisko musi spełniać następujące wymagania:
- System operacyjny: Windows 10/11, macOS lub Linux.
- Środowisko programistyczne: IntelliJ IDEA (Community lub Ultimate).
- SDK: JDK 17 (Java Development Kit) lub nowsze.
- Baza danych: H2 (wbudowana w aplikację, tryb in-memory).



---


## 3. Instalacja i Uruchomienie
### 3.1 Pobranie projektu:
Skopiuj folder z projektem na dysk lokalny lub sklonuj repozytorium.
### 3.2 Otwarcie projektu:
Uruchom IntelliJ IDEA i wybierz opcję `Open`, wskazując folder zawieracjący plik `pom.xml`.
### 3.3 Przywracanie pakietów (Maven):
IntelliJ IDEA powinien automatycznie wykryć projekt Maven. Jeśli się tak nie stanie:
1. Otwórz zakładkę __Maven__ (pasek po prawej stronie ekranu).
2. Kliknij ikonkę __Reload All Maven Projects__ (ikona odświeżania w kolorze czerwonym).

![alt text](images/maven.png)

3. Poczekaj, aż pobiorą się zależnośći (Spring Web, Data JPA, Lombok, H2).
### 3.4 Baza danych:
Projekt korzysta z bazy H2 w trybie in-memory. Oznacza to, że baza jest tworzona w pamięci RAM przy każdym uruchomieniu aplikacji i resetowana po jej zamknięciu. Nie wymaga instalacji zewnętrznego serwera.
### 3.5 Uruchomienie aplikacji
1. Znajdź klasę główną (`ProjektProgramowanieSiecioweBartoszLacnyApplication.java` w folderze `src/main/java`).
2. Kliknij zieloną strzałkę "Run" przy metodzie `main`.
3. Aplikacja uruchomi się na porcie `8080`.


---



## 4. Konfiguracja
### 4.1 Połączenie z bazą
Konfiguracja znajduje się w pliku `src/main/resources/application.properties`. Baza ustawiona jest w trybie ulotnym (dane znikają po restarcie).
```
# Włączenie konsoli webowej H2
spring.h2.console.enabled=true

# Adres bazy danych w pamięci RAM
spring.datasource.url=jdbc:h2:mem:testdb
spring.datasource.driverClassName=org.h2.Driver

# Dane logowania (domyślne)
spring.datasource.username=test
spring.datasource.password=123

# Dialekt bazy
spring.jpa.database-platform=org.hibernate.dialect.H2Dialect
```

### 4.2 Dostęp do narzędzi
Po uruchomieniu aplikacji dostępne są następujące adresy:
1. __Dokumentacja API (Swagger):__ `http://localhost:8080` (automatyczne przekierowanie) lub `http://localhost:8080/swagger-ui/index.html`

![alt text](images/swagger.png)

2.  __Konsola bazy danych:__ `http://localhost:8080/h2-console`, którą należy uzupełnić odpowiednimi danymi:
    - __JDBC URL:__ `jdbc:h2:mem:testdb` (Ważne: należy wpisać dokładnie ten adres)
    - __User Name:__ `test`
    - __Password:__ `123`

![alt text](images/baza_logowanie.png)



---



## 5. Instrukcja obsługi
Poniżej znajduje się szczegółowy scenariusz testowy pokazujący działanie aplikacji za pomocą interfejsu Swagger UI.
### Krok 1: Sprawdzenie kodów walut (GET)
Przed dodaniem waluty, należy sprawdzić, jakie skróty (kody) są obsługiwane przez NBP.
1. Rozwiń niebieski pasek __GET /api/wallet/available-currencies__.
2. Kliknij przycisk __Try it out__ (po prawej stronie).
3. Kliknij szeroki niebieski przycisk __Execute__.
4. W sekcji "Response body" zobaczysz listę. Znajdź interesujacy cię kod, np. `USD` (dolar) lub `EUR` (euro).

![alt text](images/waluty.png)

### Krok 2: Dodanie waluty do portfela (POST)
1. Rozwiń zielony pasek __POST /api/wallet__.
2. Kliknij przycisk __Try it out__.
3. W polu "Request body" zmień domyślne pola na wybranie przez siebie wartości np.:
```
{
  "currencyCode": "USD",
  "amount": 100
}
```
4. Kliknij __Execute__.
5. Sprawdź sekcję "Server response". Kod 200 oznacza sukces. Zobaczysz, że baza nadała wpisowi `id:1`.

![alt text](images/dodanie_waluty.png)

![alt text](images/dodanie_waluty2.png)

### Krok 3: Sprawdzenie wartości portfela (GET)
1. Rozwiń niebieski pasek __GET /api/wallet__.
2. Klinij __Try it out -> Execute__.
3. W sekcji "Response body" zobaczysz wynik. Wynik zawiera pola takie jak `valuePLN` oraz `rate` (aktualny kurs pobrany z NBP).

![alt text](images/dodana_waluta.png)

### Krok 4: Edycja ilości lub waluty (PUT)
1. Rozwiń pomarańczowy pasek __PUT /api/wallet/{id}__.
2. Kliknij __Try it out__.
3. W polu __id__ wpisz numer wpisu, który chcesz edytować (np. `1`).
4. W polu "Request body" wpisz nowe dane np.:
```
{
  "currencyCode": "USD",
  "amount": 200
}
```
_(Można też zmienić walutę z "USD" na inną)_

5. Kliknij __Execute__.
6. Otrzymasz zaktualizowny obiekt w odpowiedzi.

![alt text](images/edycja1.png)

![alt text](images/edycja2.png)

Jak widać po wykonaniu __GET__ wartość również została zaktualizowana:

![alt text](images/edycja_dziala.png)

### Krok 5: Usuwanie wpisu (DELETE):
1. Rozwiń czerwony pasek __DELETE /api/wallet/{id}__.
2. Kliknij __Try it out__.
3. W polu __id__ wpisz numer wpisu, który chcesz usunąć.
4. Kliknij __Execute__.
5. Kod 200 oznacza, że element został usunięty.

![alt text](images/usuwanie.png)

Jak widać po wykonaniu __GET__ wartość również została usunięta:

![alt text](images/usuwanie_dziala.png)

### Krok 6: Weryfikacja w Bazie Danych (H2):
Aby upewnić się, że dane są fizycznie zapisywane w tabei:
1. Wejdź na adres: `http://localhost:8080/h2-console`.
2. Upewnij się, że:
    - JDBC URL: `jdbc:h2:mem:testdb`
    - Login: `test`
    - Password: `123`
3. Kliknij __Connect__.
4. Po lewej stronie kliknij tabelę `CURRENCY_ITEM`. Po kliknięciu automatycznie powinno się uzupełnić zapytanie SQL `SELECT * FROM CURRENCY_ITEM ` (ewentualnie można wpisać je ręcznie)
5. Kliknij przycisk __Run__ (zielona ikonka u góry).
6. Po kliknięciu przycisku zostaną wypisane dane z tabeli (jeśli jakieś są dodane).

![alt text](images/baza.png)


---


## 6. Specyfikacja techniczna
### 6.1 Integracja zewnętrzna:
Aplikacja komunikuje się z API Narodowego Banku Polskiego:
- URL: `http://api.nbp.pl`
- Format danych: JSON
- Klient HTTP: `RestTemplate`

### 6.2 Specyfikacja API:
Wszystkie endpointy działają pod adresem bazowym: `http://localhost:8080/api/wallet`


---


## 7. Dodatkowe informacje
### 7.1 Wybór bazy danych
W projekcie celowo zdecydowałem się na wykorzystanie bazy danych __H2 Database__, aby maksymalnie uprościć proces uruchamiania projektu i uniknąć potrzeby instalowania zewnętrznych serwerów bazodanowych takich jak np. MySQL Server czy XAMPP.
### 7.2 Interfejs Swagger UI
Analogicznie zdecydowałem się na użycie biblioteki __SpringDoc OpenAPI (Swagger UI)__, aby ułatwić testowanie działania programu bezpośrednio w przeglądarce i uniknąć konieczności instalacji dodatkowych programów, takich jak Postman.