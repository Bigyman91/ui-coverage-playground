package ru.negorkin.playground.react.pages;

import static com.codeborne.selenide.Selenide.$;

import com.codeborne.selenide.SelenideElement;
import ru.negorkin.uicoverage.selenide.annotation.Fragment;
import ru.negorkin.uicoverage.selenide.annotation.UiElement;

/** MUI Dialog: only exists in the DOM while open, and is rendered into a portal, outside the page container. */
@Fragment(of = "dialog")
public class SaveQueryDialog {

    @UiElement(name = "Dialog")
    public final SelenideElement dialog = $(".MuiDialog-container");

    @UiElement(name = "Title")
    public final SelenideElement title = dialog.$(".MuiDialogTitle-root");

    @UiElement(name = "Query name")
    public final SelenideElement queryName = dialog.$("input#name");

    @UiElement(name = "Save")
    public final SelenideElement save = dialog.$(".MuiDialogActions-root").$$("button").last();

    @UiElement(name = "Cancel")
    public final SelenideElement cancel = dialog.$(".MuiDialogActions-root").$$("button").first();
}
