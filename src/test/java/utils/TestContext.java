package utils;

import DriverFactory.Driver;
import pages.*;
import org.openqa.selenium.WebDriver;

public class TestContext {
    private final LoginPage loginPage;
    private final HomePage homePage;
    private final LeadsPage leadsPage;
    private final QuotePage quotePage;
    private final PolicyPage policyPage;

    public TestContext() {
        this.loginPage = new LoginPage();
        this.homePage = new HomePage();
        this.leadsPage = new LeadsPage();
        this.quotePage = new QuotePage();
        this.policyPage=new PolicyPage();
    }

    public LoginPage getLoginPage() {
        return loginPage;
    }

    public HomePage getHomePage() {
        return homePage;
    }

    public LeadsPage getLeadsPage() {
        return leadsPage;
    }

    public QuotePage getQuotePage() {
        return quotePage;
    }

    public PolicyPage getPolicyPage(){
        return policyPage;
    }
}
