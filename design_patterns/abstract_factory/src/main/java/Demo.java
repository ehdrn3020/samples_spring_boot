import factories.GUIFactory;
import factories.MacOSFactory;
import factories.WindowsFactory;
import app.Application;

// 서로 맞물려 쓰이는 객체들이 다른 계열과 섞이지 않도록, 팩토리 하나만 바꿔 한 세트를 통째로 교체하기 위해
public class Demo {
    private static Application configureApplication() {
        Application app;
        GUIFactory factory;
        String osName = System.getProperty("os.name").toLowerCase();
        if (osName.contains("mac")) {
            factory = new MacOSFactory();
            app = new Application(factory);
        } else {
            factory = new WindowsFactory();
            app = new Application(factory);
        }
        return app;
    }

    public static void main(String[] args) {
        Application app = configureApplication();
        app.paint();
    }
}
