import com.automation.steps.PianoSteps;
import net.serenitybdd.junit.runners.SerenityRunner;
import net.serenitybdd.annotations.Managed;
import net.serenitybdd.annotations.Steps;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.FixMethodOrder;
import org.junit.runners.MethodSorters;
import org.openqa.selenium.WebDriver;
import net.serenitybdd.annotations.Title;
import org.junit.Before;

@RunWith(SerenityRunner.class)
@FixMethodOrder(MethodSorters.NAME_ASCENDING)
public class HimnoDeLaAlegriaTest {

    @Managed
    WebDriver driver; //Se inicializa el web driver

    @Steps
    PianoSteps pianoSteps; //Se inyecta los steps

    @Before
    public void setup() {
        driver.manage().window().maximize(); //Se maximiza el navegador
    }

    @Test
    @Title("Himno de la Alegría - Escenario 1")
    public void test01_Escenario1_HimnoDeLaAlegria() {
        pianoSteps.abrirPiano();
        String[] secuencia = {"R", "R", "Z", "X", "X", "Z", "R", "E", "W", "W", "E", "R", "R", "E", "E"};
        pianoSteps.tocarSecuencia(secuencia);
    }

    @Test
    @Title("Himno de la Alegría - Escenario 2")
    public void test02_Escenario2_HimnoDeLaAlegria() {
        pianoSteps.abrirPiano();
        String[] secuencia = {
                "R", "R", "Z", "X", "X", "Z", "R", "E", "W", "W", "E", "R", "R", "E", "E",
                "R", "R", "Z", "X", "X", "Z", "R", "E", "W", "W", "E", "R", "R", "E", "E"
        };
        pianoSteps.tocarSecuencia(secuencia);
    }

    @Test
    @Title("Himno de la Alegría - Escenario 3")
    public void test03_Escenario3_HimnoDeLaAlegria() {
        pianoSteps.abrirPiano();
        String[] secuencia = {
                "R","R","Z","X","X","Z","R","E","W","W","E","R",
                "E","W","W","E","R","W","E","R","Z","R","W","E",
                "R","Z","R","W","W","Q","X",
                "R", "R", "Z", "X", "X", "Z", "R", "E", "W", "W", "E", "R", "R", "E", "E"
        };
        pianoSteps.tocarSecuencia(secuencia);
    }
}
