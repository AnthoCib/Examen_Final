# language: es

@movimientos
Característica: Consulta de movimientos
  Como cliente del banco
  Quiero revisar los movimientos de mi cuenta
  Para controlar en qué se me va el dinero

  # La lista pagina de a 15 sobre un total de 32: al llegar al final de lo cargado
  # la app trae el siguiente bloque y el contador pasa de 15 a 30.
  Escenario: La lista carga más movimientos al desplazarse
    Dado que Jaime inició sesión con el usuario "jaime"
    Cuando abre la pantalla de movimientos
    Entonces debería ver el contador "Mostrando 15 de 32 movimientos"
    Cuando desplaza la lista hasta el final
    Entonces debería ver el contador "Mostrando 30 de 32 movimientos"
