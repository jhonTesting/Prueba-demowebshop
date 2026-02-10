Feature: Registro y Login
  Scenario: Registro de usuario exitoso
    Given Estoy en la pagina principal de registro
    When completo los datos del nuevo usuario
    Then el usuario deberia ver mensaje exitoso

  Scenario:Login de usuario exitoso
    Given Estoy en la pagina principal login
    When ingreso los datos validos
    Then valido el login del usaurio de manera correcta