package tests;

import base.BaseClass;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.GiftCardPage;

public class TS02_GiftCard extends BaseClass {

    @Test
    public void giftCardInvalidEmail() {
        System.out.println("═══════ SPRINT 2 — GIFT CARD ═══════");



        GiftCardPage gift = new GiftCardPage(driver);

        gift.closeLoginPopup();
        gift.clickGiftCardTab();
        gift.switchToNewWindow();
        gift.clickWeddingGiftCard();
        gift.selectAmount();
        gift.fillSenderDetails("Vivek", "9987654321", "test@com");
        gift.clickBuyNow();

        String error = gift.captureErrorMessage();
        Assert.assertFalse(error.isEmpty(), "Error message should not be empty");

        System.out.println("✔ Sprint 2 Complete");
    }
}