# language: es

@perfil
Característica: Cierre de sesión
  Como cliente del banco
  Quiero cerrar mi sesión desde el perfil
  Para que nadie pueda entrar a mis cuentas si dejo el teléfono a mano

  Escenario: Cerrar sesión regresa a la pantalla de login
    Dado que Jaime inició sesión con el usuario "jaime"
    Cuando abre la pantalla de perfil
    Y pulsa el botón Cerrar sesión
    Entonces debería regresar a la pantalla de login

  # La app limpia la pila de actividades al salir, así que el botón atrás abandona la
  # aplicación en lugar de devolver al dashboard. Por eso se valida la pantalla en foco
  # y no la visibilidad de un elemento: con la app en segundo plano no hay árbol de
  # vistas que consultar.
  Escenario: El botón atrás no reingresa al dashboard tras cerrar sesión
    Dado que Jaime inició sesión con el usuario "jaime"
    Y abre la pantalla de perfil
    Y pulsa el botón Cerrar sesión
    Cuando presiona el botón atrás del sistema
    Entonces no debería reingresar al dashboard
