package za.ac.cput.domain.Domain;

import java.util.List;

public class Job {

    private String title;
    private List<Position> positions;

    public Job(String title) {
        this.title = title;
    }
    //getters
    public String getTitle() {
        return title;
    }

    public List<Position> getPositions() {
        return positions;
    }
    //setters
    public void setTitle(String title) {
        this.title = title;
    }

    public void setPositions(List<Position> positions) {
        this.positions = positions;
    }

    @Override
    public String toString() {
        return "Job{" +
                "title='" + title + '\'' +
                ", positions=" + positions +
                '}';
    }
}
