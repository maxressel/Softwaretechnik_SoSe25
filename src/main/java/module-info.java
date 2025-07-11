module app {
    // transitively requires javafx.base and javafx.graphics
    requires javafx.controls;
    // for jython integration
    requires java.scripting;
    requires javafx.graphics;
  
    // export javafx.application.Application implementation's package
    // to at least javafx.graphics
    exports de.hsrm.mi.raumplaner to javafx.graphics;
  }