package pe.edu.continental.vetcita.persistencia;

import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.PersistenceConfiguration;
import pe.edu.continental.vetcita.dominio.Cita;
import pe.edu.continental.vetcita.dominio.Mascota;

public final class FabricaPersistencia {

    private static final String UNIDAD = "vetcita";
    private static final String PROVEEDOR = "org.hibernate.jpa.HibernatePersistenceProvider";

    private FabricaPersistencia() {
    }

    public static EntityManagerFactory crear(ConfiguracionBd bd) {
        return new PersistenceConfiguration(UNIDAD)
                .provider(PROVEEDOR)
                .managedClass(Mascota.class)
                .managedClass(Cita.class)
                .property(PersistenceConfiguration.JDBC_URL, bd.url())
                .property(PersistenceConfiguration.JDBC_USER, bd.usuario())
                .property(PersistenceConfiguration.JDBC_PASSWORD, bd.clave())
                .property("hibernate.hbm2ddl.auto", "update")
                .property("hibernate.show_sql", true)
                .createEntityManagerFactory();
    }
}