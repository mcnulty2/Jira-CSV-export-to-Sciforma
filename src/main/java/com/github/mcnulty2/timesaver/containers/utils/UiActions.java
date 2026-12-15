package com.github.mcnulty2.timesaver.containers.utils;

import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.Keys;
import org.openqa.selenium.interactions.Actions;

import java.time.Duration;

public final class UiActions {

    private UiActions() {
        // Utility class
    }

    public static void typeSlowly(SelenideElement element, String text, long delayInMillis) {
        Actions actions = new Actions(element.getWrappedDriver());
        actions.click(element);
        actions.keyDown(Keys.CONTROL).sendKeys("a").keyUp(Keys.CONTROL).sendKeys(Keys.BACK_SPACE);

        for (char ch : text.toCharArray()) {
            actions.sendKeys(String.valueOf(ch))
                    .pause(Duration.ofMillis(delayInMillis));
        }
        actions.build().perform();
    }

    public static void typeSlowlyWithRetry(SelenideElement cell, String text, long delayInMillis, int maxRetries) {
        int attempt = 0;
        while (attempt < maxRetries && !isTextRegistered(cell, text)) {
            typeSlowly(cell, text, delayInMillis);
            attempt++;
        }
    }

    private static boolean isTextRegistered(SelenideElement cell, String expectedText) {
        if (cell.find("input").exists()) {
            return expectedText.equals(cell.find("input").attr("value"));
        }
        if (cell.find("textarea").exists()) {
            return expectedText.equals(cell.find("textarea").attr("value"));
        }
        return expectedText.equals(cell.getText().trim());
    }
}