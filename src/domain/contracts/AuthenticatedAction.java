package domain.contracts;

import domain.model.Pasajero;

public abstract class AuthenticatedAction<T> implements Action<T> {

    static String METODO_INVALIDO = "Esta accion requiere sesión de usuario.";

    protected Pasajero pasajero;

    public abstract void ingresarDatos(Pasajero pasajero);

    @Override
    public void ingresarDatos() {
        throw new UnsupportedOperationException(METODO_INVALIDO);
    }
}
