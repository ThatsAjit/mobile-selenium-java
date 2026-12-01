package com.mobilestore.bdd.steps;

import com.mobilestore.bdd.context.ScenarioContext;
import com.mobilestore.pages.AccountPages;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import java.util.List;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

public class AccountSteps {

    private final ScenarioContext ctx;

    public AccountSteps(ScenarioContext ctx) {
        this.ctx = ctx;
    }

    @When("I register a new account with a unique e-mail")
    public void iRegisterANewAccountWithAUniqueEmail() {
        String email = "bdd." + System.currentTimeMillis() + "@example.com";
        String password = "Secret123!";
        AccountPages account = new AccountPages(ctx.driver()).openRegister();
        account.register("Bdd", "Tester", email, "0123456789", password);
        ctx.setAccount(account);
        ctx.rememberRegistration(email, password);
    }

    @When("I open the registration page")
    public void iOpenTheRegistrationPage() {
        ctx.setAccount(new AccountPages(ctx.driver()).openRegister());
    }

    @When("I submit the registration form empty")
    public void iSubmitTheRegistrationFormEmpty() {
        ctx.account().submit();
    }

    @When("I log out")
    public void iLogOut() {
        ctx.setAccount(new AccountPages(ctx.driver()).logout());
    }

    @When("I log in with the new account")
    public void iLogInWithTheNewAccount() {
        AccountPages account = new AccountPages(ctx.driver()).openLogin();
        account.login(ctx.registeredEmail(), ctx.registeredPassword());
        ctx.setAccount(account);
    }

    @Then("I see the page heading {string}")
    public void iSeeThePageHeading(String heading) {
        assertEquals(ctx.page().pageHeading(), heading, "Page heading");
    }

    @Then("I see the warning {string}")
    public void iSeeTheWarning(String warning) {
        assertEquals(ctx.page().warningMessage(), warning, "Warning");
    }

    @Then("the registration form shows the errors:")
    public void theRegistrationFormShowsTheErrors(List<String> expected) {
        List<String> errors = ctx.account().fieldErrors();
        for (String e : expected) {
            assertTrue(errors.contains(e), e + " in " + errors);
        }
    }
}
