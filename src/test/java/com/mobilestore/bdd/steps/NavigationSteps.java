package com.mobilestore.bdd.steps;

import com.mobilestore.bdd.context.ScenarioContext;
import com.mobilestore.pages.CategoryPage;
import com.mobilestore.pages.SearchPage;
import com.mobilestore.pages.StorePage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import java.util.List;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

public class NavigationSteps {

    private final ScenarioContext ctx;

    public NavigationSteps(ScenarioContext ctx) {
        this.ctx = ctx;
    }

    @Given("I open the store on a phone")
    public void iOpenTheStoreOnAPhone() {
        ctx.setPage(new StorePage(ctx.driver()).open());
    }

    @When("I open the menu")
    public void iOpenTheMenu() {
        ctx.page().openMenu();
    }

    @When("I choose the {string} category")
    public void iChooseTheCategory(String name) {
        ctx.setPage(ctx.page().chooseCategory(name));
    }

    @When("I search for {string}")
    public void iSearchFor(String term) {
        ctx.setPage(ctx.page().search(term));
    }

    @Then("the viewport is narrower than {int} pixels")
    public void theViewportIsNarrowerThanPixels(int max) {
        long width = ctx.page().viewportWidth();
        assertTrue(width < max, "Viewport width " + width);
    }

    @Then("the menu button is visible")
    public void theMenuButtonIsVisible() {
        assertTrue(ctx.page().isMenuButtonVisible(), "Hamburger button visible");
    }

    @Then("the category menu is collapsed")
    public void theCategoryMenuIsCollapsed() {
        assertTrue(ctx.page().isMenuCollapsed(), "Menu collapsed");
    }

    @Then("the category menu lists:")
    public void theCategoryMenuLists(List<String> expected) {
        List<String> categories = ctx.page().menuCategories();
        for (String c : expected) {
            assertTrue(categories.contains(c), c + " in " + categories);
        }
    }

    @Then("the category page heading is {string}")
    public void theCategoryPageHeadingIs(String heading) {
        assertEquals(((CategoryPage) ctx.page()).heading(), heading, "Category heading");
    }

    @Then("the search heading is {string}")
    public void theSearchHeadingIs(String heading) {
        assertEquals(((SearchPage) ctx.page()).heading(), heading, "Search heading");
    }

    @Then("the products listed are:")
    public void theProductsListedAre(List<String> expected) {
        assertEquals(ctx.page().productNames(), expected, "Products listed");
    }

    @Then("I see the message {string}")
    public void iSeeTheMessage(String message) {
        ctx.page().waitUntilMessage(message);
        assertTrue(ctx.page().hasContentMessage(message), "Content message: " + message);
    }
}
