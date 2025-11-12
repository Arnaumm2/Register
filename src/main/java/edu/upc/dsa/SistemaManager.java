package edu.upc.dsa;

import edu.upc.dsa.models.*;

import java.util.Collection;

public interface SistemaManager {
    void registrarUsuari(User user);
    User getUsuari(Integer idUsuari);
    int sizeUsuaris();
    User getUsuariByEmail(String email);
    Collection<User> getAllUsuaris();

}
