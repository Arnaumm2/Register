package edu.upc.dsa;
import edu.upc.dsa.models.*;

import org.apache.log4j.LogManager;
import org.apache.log4j.Logger;

import java.util.*;

public class SistemaManagerImpl implements SistemaManager {
    private static SistemaManager instance;
    private static final Logger logger = LogManager.getLogger(SistemaManagerImpl.class);
    private Map<Integer, User> users;
    private int nextUsuariId;


    private SistemaManagerImpl() {
        this.users = new HashMap<>();
        this.nextUsuariId = 1;
    }
    public static SistemaManager getInstance() {
        if (instance==null) instance = new SistemaManagerImpl();
        return instance;
    }

    @Override
    public void registrarUsuari(User user) {
        logger.info("Inici registrarUsuari: " + user);

        if (user == null || user.getEmail() == null || user.getPassword() == null
                || user.getNom() == null || user.getCognom() == null) {
            logger.error("Usuari o camps obligatoris nuls");
            throw new IllegalArgumentException("Dades d'usuari incorrectes");
        }

        // Comprovem que no hi hagi cap email repetit
        for (User u : users.values()) {
            if (u.getEmail().equalsIgnoreCase(user.getEmail())) {
                logger.error("Ja existeix un usuari amb el correu: " + user.getEmail());
                throw new IllegalArgumentException("Ja existeix un usuari amb aquest correu");
            }
        }

        user.setIdUsuari(nextUsuariId++);
        users.put(user.GetIdUsuari(), user);
        logger.info("Usuari registrat correctament. ID: " + user.GetIdUsuari() + " Nom: " + user.getNom() + " Cognom: " + user.getCognom());
    }

    @Override
    public User getUsuari(Integer idUsuari) {
        return users.get(idUsuari);
    }

    public User getUsuariByEmail(String email) {
        for (User u : users.values()) {
            if (u.getEmail().equalsIgnoreCase(email)) {
                return u;
            }
        }
        return null;
    }

    @Override
    public int sizeUsuaris() {
        return users.size();
    }

    public Collection<User> getAllUsuaris() {
        return users.values();
    }
}


