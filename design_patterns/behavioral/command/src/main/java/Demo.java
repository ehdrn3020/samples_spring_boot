import editor.Editor;

// 요청(할 일)을 객체로 만들어서, 요청하는 쪽과 실제로 처리하는 쪽을 분리하고, 그 요청을 실행 할 수 있게 하는 것이 목적
public class Demo {
    public static void main(String[] args) {
        Editor editor = new Editor();
        editor.init();
    }
}