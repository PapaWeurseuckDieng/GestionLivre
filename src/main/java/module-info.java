module sn.gestionlivres {
    requires javafx.controls;
    requires javafx.fxml;
    requires jakarta.persistence;
    requires static lombok;
    requires org.hibernate.orm.core;


    opens sn.gestionlivres to javafx.fxml, javafx.base;
    opens sn.gestionlivres.entity to org.hibernate.orm.core;

    exports sn.gestionlivres;
    exports sn.gestionlivres.entity;
}