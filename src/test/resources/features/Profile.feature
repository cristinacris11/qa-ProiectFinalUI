Feature: Căutare utilizatori și Editare Profil

  Background:
    Given Utilizatorul este autentificat în aplicație cu contul de test

  Scenario: Căutarea unui utilizator și accesarea profilului său
    Given Utilizatorul se află pe pagina principală a feed-ului
    When Caută utilizatorul după numele "Ion Popescu" în bara de căutare
    And Selectează utilizatorul din lista de rezultate
    Then Profilul lui "Ion Popescu" este afișat cu succes

