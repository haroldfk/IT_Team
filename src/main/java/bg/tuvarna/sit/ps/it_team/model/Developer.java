package bg.tuvarna.sit.ps.it_team.model;

import java.util.ArrayList;
import java.util.List;

public class Developer {
    private final String name;
    private final Level level;
    private final List<Technology> skills;

    public Developer(String name, Level level, List<Technology> skills) {
        if (name.trim().isEmpty() || skills.isEmpty() || level == null) {
            throw new IllegalArgumentException("Please, enter a name and at least one skill!");
        }
        this.name = name;
        this.level = level;
        this.skills = new ArrayList<>(skills);
    }

    public String getName() {
        return name;
    }

    public Level getLevel() {
        return level;
    }

    public List<Technology> getSkills() {
        return skills;
    }
}
