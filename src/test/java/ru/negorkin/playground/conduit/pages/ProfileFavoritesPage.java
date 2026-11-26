package ru.negorkin.playground.conduit.pages;

import ru.negorkin.uicoverage.selenide.annotation.Page;

/** Favorited Posts tab: a child route with the same profile header. */
@Page(url = "/profile/{username}/favorites")
public class ProfileFavoritesPage extends ProfilePage {
}
