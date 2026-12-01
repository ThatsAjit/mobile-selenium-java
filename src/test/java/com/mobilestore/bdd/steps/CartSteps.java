package com.mobilestore.bdd.steps;

import com.mobilestore.bdd.context.ScenarioContext;
import com.mobilestore.pages.CartPage;
import com.mobilestore.pages.CategoryPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import static org.testng.Assert.assertEquals;

public class CartSteps {

    private final ScenarioContext ctx;

    public CartSteps(ScenarioContext ctx) {
        this.ctx = ctx;
    }

    @Given("I open the {string} product page")
    public void iOpenTheProductPage(String name) {
        CategoryPage phones = ctx.page().openMenu().chooseCategory("Phones & PDAs");
        ctx.setProduct(phones.openProduct(name));
    }

    @When("I add the product to the cart")
    public void iAddTheProductToTheCart() {
        ctx.product().addToCart();
    }

    @When("I open the cart page")
    public void iOpenTheCartPage() {
        ctx.setCart(new CartPage(ctx.driver()).open());
    }

    @When("I change the quantity of {string} to {int}")
    public void iChangeTheQuantityOfTo(String product, int quantity) {
        ctx.cart().setQuantity(product, quantity);
    }

    @When("I remove {string} from the cart")
    public void iRemoveFromTheCart(String product) {
        ctx.cart().remove(product);
    }

    @Then("the product name is {string}")
    public void theProductNameIs(String name) {
        assertEquals(ctx.product().name(), name, "Product name");
    }

    @Then("the product price is {string}")
    public void theProductPriceIs(String price) {
        assertEquals(ctx.product().price(), price, "Product price");
    }

    @Then("I see the success message {string}")
    public void iSeeTheSuccessMessage(String message) {
        assertEquals(ctx.page().successMessage(), message, "Success message");
    }

    @Then("the header cart total is {string}")
    public void theHeaderCartTotalIs(String total) {
        assertEquals(ctx.page().headerCartTotal(), total, "Header cart total");
    }

    @Then("the cart lists {string} with quantity {int} and total {string}")
    public void theCartListsWithQuantityAndTotal(String product, int quantity, String total) {
        assertEquals(ctx.cart().quantity(product), String.valueOf(quantity), "Quantity");
        assertEquals(ctx.cart().lineTotal(product), total, "Line total");
    }
}
