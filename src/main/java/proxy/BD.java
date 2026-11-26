package proxy;

import java.util.HashMap;
import java.util.Map;

public class BD {
    private static Map<Integer, Morador> moradores = new HashMap<>();

    public static Morador getMorador(Integer apartamento) {
        return moradores.get(apartamento);
    }

    public static void addMorador(Morador morador) {
        moradores.put(morador.getApartamento(), morador);
    }
}
