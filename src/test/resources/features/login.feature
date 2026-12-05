# language: es

Característica: Inicio de sesión en ACME Bank

  Escenario: Configuracion del WebDriver
    Dado que el usuario abre la pagina de ACME Bank

  Escenario: Login exitoso
    Dado que el usuario abre la pagina de ACME Bank
    Cuando ingresa el usuario "admin"
    Y ingresa la contraseña "12345"
    Y hace clic en el boton Login
    Entonces debe visualizar el mensaje "Bienvenido, admin"
