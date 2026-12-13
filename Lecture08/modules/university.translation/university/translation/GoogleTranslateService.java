package university.translation;
public class GoogleTranslateService implements TranslationService {
    public void translate(String text) {
        System.out.println(text + " -> Привіт, світе (демо)");
    }
}
