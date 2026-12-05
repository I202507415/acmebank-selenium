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

  Escenario: Credenciales invalidas
    Dado que el usuario abre la pagina de ACME Bank
    Cuando ingresa el usuario "usuarioIncorrecto"
    Y ingresa la contraseña "00000"
    Y hace clic en el boton Login
    Entonces debe visualizar el mensaje "Credenciales inválidas"

  Escenario: Campos vacios
    Dado que el usuario abre la pagina de ACME Bank
    Cuando hace clic en el boton Login
    Entonces debe visualizar el mensaje "Todos los campos son obligatorios"
