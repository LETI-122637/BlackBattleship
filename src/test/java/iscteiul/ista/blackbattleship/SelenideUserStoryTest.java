package iscteiul.ista.blackbattleship;

import com.codeborne.selenide.Condition;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import org.junit.jupiter.api.Test;
import static com.codeborne.selenide.Selenide.*;
import static com.codeborne.selenide.Selectors.byText;

@Epic("Batalha Naval")
@Feature("Testes com Selenide")
public class SelenideUserStoryTest {
    @Test
    public void testJogarContraRobot() {
        open("https://papergames.io/en/battleship");
        $(byText("Play vs robot")).shouldBe(Condition.visible);
    }
}