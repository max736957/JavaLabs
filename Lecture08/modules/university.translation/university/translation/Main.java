package university.translation;
import java.util.ServiceLoader;
public class Main {
    public static void main(String[] args) {
        ServiceLoader<TranslationService> loader =
                ServiceLoader.load(TranslationService.class);
        for (TranslationService service : loader) {
            service.translate("Hello, world");
        }
    }
}
