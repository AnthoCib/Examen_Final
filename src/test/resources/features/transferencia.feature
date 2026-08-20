# language: es

@transferencia
Característica: Transferencia a beneficiarios
  Como cliente del banco
  Quiero transferir dinero a mis beneficiarios registrados
  Para pagar mis compromisos sin ir a una agencia

  Antecedentes:
    Dado que Jaime inició sesión con el usuario "jaime"

  Escenario: Transferencia exitosa a un beneficiario
    Cuando transfiere 250.50 al beneficiario "Luis Ramos"
    Y acepta el diálogo de confirmación
    Entonces debería ver un número de operación generado
    Y el saldo debería quedar en "S/ 4,599.50"

  Escenario: El monto excede el límite por operación
    Cuando intenta transferir 3500 al beneficiario "Maria Torres"
    Entonces debería ver el mensaje de error "Excede el límite de S/ 3,000.00 por operación"

  # El usuario "sinsaldo" tiene su propia cartera de beneficiarios: solo Pedro Salas.
  # Los beneficiarios de "jaime" no le son visibles.
  Escenario: El usuario sin saldo no puede transferir
    Dado que cambia de sesión al usuario "sinsaldo"
    Cuando intenta transferir 100 al beneficiario "Pedro Salas"
    Entonces debería ver el mensaje de error "Saldo insuficiente"
