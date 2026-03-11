package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class PolicyPage extends BasePage {
    @FindBy(xpath = "//span[text()='Policy']/parent::div")
    private WebElement policyMenu;
    @FindBy(xpath = "//span[text()='Issue Policy']/parent::button")
    private WebElement issuePolicyButton;
    @FindBy(xpath = "//span[text()='Reconcile']/parent::button")
    private WebElement reconcileButton;
    @FindBy(name = "policy_number")
    private WebElement policyNumberField;
    @FindBy(name = "start_date")
    private WebElement policyStartDateField;
    @FindBy(name = "end_date")
    private WebElement policyEndDateField;
    @FindBy(name = "invoice_number")
    private WebElement invoiceNumberField;
    @FindBy(name = "invoice_date")
    private WebElement invoiceDateField;
    @FindBy(xpath = "//div[@name='sale_support_uw_id']/child::div/input")
    private WebElement saleSupportUnderwriterField;
    @FindBy(xpath = "//div[@name='closing_document_ids']/preceding::a[text()='Add a line']")
    private WebElement policyDocAddButton;
    @FindBy(xpath = "//button[contains(@class,'o_upload_button')]/following-sibling::input")
    private WebElement policyDocUploadFileButton;
    @FindBy(xpath = "//span[text()='Invoice']/parent::button")
    private WebElement invoiceButton;
    @FindBy(xpath = "//span[text()='Send']/parent::button")
    private WebElement sendButton;
    @FindBy(xpath = "//div[@name='underwriter_id']/child::div/input")
    private WebElement underwriterField;

    @FindBy(xpath = "//div[text()='Loading...']")
    private WebElement loadingIndicator;

    @FindBy(xpath = "//div[@name='document_id']/child::div/input")
    private WebElement documentDropdown;

    public void clickPolicyMenu() {
        click(policyMenu);
        waitForLoadingToDisappear(loadingIndicator);
    }

    public void clickIssuePolicyButton() {
        click(issuePolicyButton);
        waitForLoadingToDisappear(loadingIndicator);
    }

    public void clickReconcileButton() {
        click(reconcileButton);
        waitForLoadingToDisappear(loadingIndicator);
    }

    public void completePolicyDetails() {
        sendKeys(policyNumberField, generateRandomNumber(7));
        scrollToElement(policyNumberField);
        sendKeys(invoiceNumberField, generateRandomNumber(7));
        enterSaleSupportUnderwriter();
        selectCustomDate(policyStartDateField, 1);
        waitForLoadingToDisappear(loadingIndicator);
        if (policyEndDateField.getText() == null) {
            selectCustomDate(policyEndDateField, 365);
        }
        selectCustomDate(invoiceDateField, 0);
    }

    public void enterSaleSupportUnderwriter() {
        enterAndSelectTheText(saleSupportUnderwriterField, "Karthika Lakshmi B");
    }

    public void uploadPolicyDocument() {
        click(policyDocAddButton);
        enterAndSelectTheText(documentDropdown, "Loss report");
        waitForLoadingToDisappear(loadingIndicator);
        uploadFileUsingJs(policyDocUploadFileButton, "pdf_testdata.pdf");
        waitForInvisibilityOfElement(policyDocUploadFileButton);
        waitForLoadingToDisappear(loadingIndicator);
    }

    public void clickInvoiceButton() {
        click(invoiceButton);
        waitForLoadingToDisappear(loadingIndicator);
    }

    public void clickSendButton() {
        click(sendButton);
        waitForLoadingToDisappear(loadingIndicator);
        waitForInvisibilityOfElement(sendButton);
    }
}