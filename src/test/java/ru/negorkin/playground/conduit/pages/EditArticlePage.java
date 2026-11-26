package ru.negorkin.playground.conduit.pages;

import ru.negorkin.uicoverage.selenide.annotation.Page;

/** Same form as the new-article editor, different route. */
@Page(url = "/editor/{slug}")
public class EditArticlePage extends EditorPage {
}
