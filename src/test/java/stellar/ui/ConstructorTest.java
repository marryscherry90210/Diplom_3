package stellar.ui;

import io.qameta.allure.Allure;
import io.qameta.allure.Epic;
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
    public void switchesIngredientCategory() {
        Section start = target == Section.BUNS ? Section.SAUCES : Section.BUNS;
        constructor.activeSection(Section.BUNS);
        if (start != Section.BUNS) {
            constructor.select(start);
        }
        assertEquals(start.label(), constructor.activeSection(start));

        Allure.step("Перейти к разделу «" + target.label() + "»", () -> constructor.select(target));
        assertEquals(target.label(), constructor.activeSection(target));
    }
}
