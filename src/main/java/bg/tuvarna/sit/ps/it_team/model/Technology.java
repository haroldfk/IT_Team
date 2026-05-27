package bg.tuvarna.sit.ps.it_team.model;

public enum Technology {
    JAVA("Java"),
    JAVAFX("JavaFX"),
    SPRING_BOOT("Spring Boot"),
    SQL("SQL"),
    GIT("Git"),
    JAVASCRIPT("JavaScript"),
    DOCKER("Docker");

    private final String displayName;

    Technology(String displayName) {
        this.displayName = displayName;
    }

    @Override
    public String toString() {
        return displayName;
    }
}

