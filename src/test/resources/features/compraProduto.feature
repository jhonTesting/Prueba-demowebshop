Feature: Compra exitosa
  Scenario: Añadir producto al carrito con tarjeta de credito
    Given  el usuario logueado en la aplicacion
    When selecciona un producto
    And agrega los productos al carrito de compraas
    Then el usuario deberia ver el chechouit exitoso