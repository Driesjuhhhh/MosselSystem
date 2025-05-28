# AON1

Dit project bestaat uit een frontend en een backend. Volg de onderstaande stappen om het project vanaf nul op te zetten.

## Vereisten

- [Node.js](https://nodejs.org/) (versie 14 of hoger)
- [npm](https://www.npmjs.com/)
- [Java Development Kit (JDK)](https://www.oracle.com/java/technologies/javase-jdk11-downloads.html) (versie 11 of hoger)
- [Maven](https://maven.apache.org/)

## Backend Setup

1. **Clone de repository:**

    ```bash
    git clone https://github.com/PXL-Digital-Research-Project/2425-REPO-AON01.git
    cd 2425-REPO-AON01/BACKEND
    ```

2. **Installeer de afhankelijkheden:**

    Maven zal automatisch de afhankelijkheden downloaden wanneer je het project bouwt.

3. **Start de backend server:**

    ```bash
    ./mvnw spring-boot:run
    ```

    De backend server zal draaien op [http://localhost:8082](http://localhost:8082).
    De backend h2 is beschikbaar op [http://localhost:8082/h2-console](http://localhost:8082/h2-console).

## Frontend Setup

1. **Navigeer naar de frontend map:**

    ```bash
    cd ../FRONTEND/mosselsouper
    ```

2. **Installeer de afhankelijkheden:**

    Gebruik npm om de afhankelijkheden te installeren.

    ```bash
    npm install
    ```

3. **Start de frontend development server:**

    ```bash
    npm run dev
    ```

    De frontend server zal draaien op [http://localhost:3000](http://localhost:3000).

## Database Setup

De backend gebruikt een in-memory H2 database. Er is geen extra configuratie nodig. De database console is toegankelijk op [http://localhost:8082/h2-console](http://localhost:8082/h2-console).

# App omschrijving

De app Chiro Wilduraantjes is een applicatie die door de medewerkers van de Chiro gebruikt kan worden voor de verkoop van gerechten. Bij het openen van de app wordt de gebruiker doorgestuurd naar een loginpagina. Daar kan men inloggen met een specifieke rol als medewerker.
Via het logo kan men op elk moment navigeren naar de startpagina of de Chiro-homepagina. Na het inloggen komt men terecht op een scherm met vier grote kaders, waarbij elk kader een specifieke taak of functionaliteit voorstelt.
In het gedeelte Kassa kunnen klanten worden opgezocht en hun bestellingen bekeken. Het is mogelijk om gerechten toe te voegen, te verwijderen of aan te passen. Zodra een tafelnummer wordt toegewezen aan een klant, wordt deze wijziging automatisch weergegeven in het Zaal-overzicht.

Vanuit het zaal-overzicht kan men ook doorklikken naar de details van een klant, waar klantgegevens en bestellingen beschikbaar zijn. Net als in het kassascherm kunnen hier gegevens worden aangepast, verwijderd of geüpdatet. Ook kunnen er opmerkingen aan een bestelling worden toegevoegd.

Wanneer een bestelling in orde is, kan één specifiek gerecht of de volledige bestelling doorgestuurd worden naar de Keuken. De keuken krijgt dan de gerechten te zien en kan elk gerecht afvinken naarmate ze bereid worden. Wanneer het aantal van een gerecht op nul staat, wordt het automatisch verwijderd en beschouwd als afgehandeld. In de tussentijd ziet de zaal of een gerecht in bereiding is of klaarstaat.

De keuken heeft daarnaast de mogelijkheid om een mosseltimer te activeren wanneer zij bezig zijn met het gerecht. Bij activatie wordt deze timer weergegeven op een apart scherm.

Tot slot is er ook een Historiek-functie. Indien een gerecht per ongeluk werd verwijderd terwijl het nog niet volledig was afgewerkt, kan dit gerecht via de historiek opnieuw worden opgehaald.

Er zijn daarnaast twee extra functionaliteiten toegevoegd:
* Adminpagina – Via deze pagina kunnen nieuwe gerechten worden toegevoegd of bestaande gerechten worden verwijderd uit de gerechtenkaart.
* Bestelformulier voor klanten – Hiermee kunnen klanten zelf een bestelling plaatsen. Er is een controle ingebouwd die nagaat of alle velden correct zijn ingevuld voordat de bestelling wordt verstuurd.


## Belangrijke Links

- [Spring Boot Documentatie](https://spring.io/projects/spring-boot)
- [Vue.js Documentatie](https://vuejs.org/)
- [Vuetify Documentatie](https://vuetifyjs.com/)


