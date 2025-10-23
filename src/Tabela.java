import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.lang.annotation.ElementType;

// Define onde a anotação pode ser usada (em classes, no caso)
@Target(ElementType.TYPE)

// Define quando a anotação estará disponível (em tempo de execução)
@Retention(RetentionPolicy.RUNTIME)
public @interface Tabela {
    String value(); // Atributo que representa o nome da tabela
}