public class TrainingModule {
    String title;
    int durationInHrs;

    public TrainingModule(String title, int durationInHrs) {
        this.title = title;
        this.durationInHrs = durationInHrs;
    }

    public void showModule() {
        System.out.println("\nTraining Module: " + title + " | Duration: " + durationInHrs + " hrs");
    }
}
