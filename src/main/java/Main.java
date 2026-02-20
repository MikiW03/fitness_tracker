import controller.FitnessTrackerController;
import view.FitnessTrackerView;

public class Main {
    public static void main(String[] args) {
        FitnessTrackerView view = new FitnessTrackerView();
        FitnessTrackerController controller = new FitnessTrackerController(view);
    }
}
