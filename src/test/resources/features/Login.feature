Feature: Login

Scenario: Autentificare cu succes folosind credențiale valide
    Given Utilizatorul se află pe pagina de login hapifyMe
    When Introduce email-ul "dad@yahoo.com" și parola "Test123!"
    And Apasă pe butonul de login
    Then Este redirecționat către pagina principală Feed

  Scenario Outline: Autentificare eșuată folosind credențiale invalide
    Given Utilizatorul se află pe pagina de login hapifyMe
    When Introduce email-ul "<email>" și parola "<parola>"
    And Apasă pe butonul de login
    Then Un mesaj de eroare corespunzător este afișat

    Examples:
      | email               | parola         |
      | gresit@email.com    | ParolaSimpla123|
      | testuser@hapify.com | parolaGresita  |
