package stellar.ui;

import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.junit4.DisplayName;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import stellar.ui.pages.ConstructorPage.Section;

import static org.junit.Assert.assertEquals;

@Epic("Конструктор")
@RunWith(Parameterized.class)
public class ConstructorTest extends UiTest {
    @Parameterized.Parameters(name = "{0}")
    public static Object[] sections() {
        return Section.values();
    }

    private final Section target;

    public ConstructorTest(Section target) {
        this.target = target;
    }

    @Test
    @DisplayName("Переключение раздела конструктора")
    @Description("При переходе на вкладку ингредиентов выбранный раздел становится активным.")
    public void switchesIngredientCategory() {
        if (target.label().equals(constructor.currentSection())) {
            Section start = target == Section.BUNS ? Section.SAUCES : Section.BUNS;
            constructor.select(start);
            assertEquals(start.label(), constructor.activeSection(start));
        }

        constructor.select(target);
        assertEquals(target.label(), constructor.activeSection(target));
    }
}
