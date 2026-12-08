public class Program {
    public static void main(String[] args) {
        Model model = new Model();
        EnglishObserver obs1 = new EnglishObserver(model);
        FrenchObserver obs2 = new FrenchObserver(model);
        model.addObserver(obs1);
        model.addObserver(obs2);
        model.setValue(10);
        model.setValue(20);
    }
}
