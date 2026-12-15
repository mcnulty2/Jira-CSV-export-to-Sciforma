package com.github.mcnulty2.timesaver.containers;

import com.codeborne.selenide.SelenideElement;
import com.github.mcnulty2.timesaver.containers.utils.UiActions;
import lombok.extern.slf4j.Slf4j;
import org.openqa.selenium.By;

import java.util.List;

import static com.codeborne.selenide.Selenide.$;

@Slf4j
public class HoursContainer {

    private HoursContainer() {
        // No public Constructor
    }

    public static void logHoursForProject(String project, List<String> weeklyTimes) throws InterruptedException {
        SelenideElement projectElem = $(By.xpath("//div[contains(text(), '" + project + "')]"));
        if (projectElem.exists()) {
            SelenideElement day = projectElem.ancestor("tr").sibling(0).find(By.tagName("td")).sibling(1);
            while (!day.exists() || !day.isDisplayed()) {
                Thread.sleep(2000);
            }
            for (String hoursForDay : weeklyTimes) {
                if (!hoursForDay.replace(",", ".").equals("0.00")) {
                    UiActions.typeSlowlyWithRetry(day, hoursForDay, 100, 10);
                }
                day = day.sibling(0);
            }
        }
    }
}