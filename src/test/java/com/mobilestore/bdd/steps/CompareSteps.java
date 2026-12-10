package com.mobilestore.bdd.steps;

import com.mobilestore.bdd.context.ScenarioContext;
import com.mobilestore.pages.ComparePage;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import java.util.List;
import java.util.Map;

import static org.testng.Assert.assertEquals;

public class CompareSteps {

    private final ScenarioContext ctx;
    private ComparePage compare;
    private String reviewReply;

    public CompareSteps(ScenarioContext ctx) {
        this.ctx = ctx;
    }

    @When("I add the product to the comparison")
    public void iAddTheProductToTheComparison() {
        ctx.product().addToCompare();
    }

    @When("I open the comparison page")
    public void iOpenTheComparisonPage() {
        compare = new ComparePage(ctx.driver()).open();
        ctx.setPage(compare);
    }

    @When("I switch the currency to {string}")
    public void iSwitchTheCurrencyTo(String code) {
        ctx.product().switchCurrency(code);
    }

    @When("I write a review as {string} rated {int} saying {string}")
    public void iWriteAReviewAsRatedSaying(String name, int rating, String text) {
        reviewReply = ctx.product().writeReview(name, rating, text);
    }

    @Then("the comparison lists:")
    public void theComparisonLists(Map<String, String> expected) {
        assertEquals(compare.productNamesCompared(), List.copyOf(expected.keySet()), "Products compared");
        assertEquals(compare.prices(), List.copyOf(expected.values()), "Prices compared");
    }

    @Then("the review warning is {string}")
    public void theReviewWarningIs(String warning) {
        assertEquals(reviewReply, warning);
    }
}
