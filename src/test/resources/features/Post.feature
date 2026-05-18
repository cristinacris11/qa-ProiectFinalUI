Feature: Gestionare Postări pe Feed

  Background:
    Given Utilizatorul este autentificat în aplicație cu contul de test

  Scenario: Crearea unei postări noi cu text pe Feed
    Given Utilizatorul se află pe pagina principală a feed-ului
    When Introduce textul "Salutare! Acesta este un test automatizat cu Selenide." în zona de postare
    And Apasă pe butonul "Postează"
    Then Noua postare ar trebui să fie vizibilă în vârful feed-ului