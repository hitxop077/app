package com.paytmbank.walletnew.utilitycommon;

import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public enum PassbookType {
    UPI(-6, "upi"),
    FIXED_DEPOSIT(-5, "fixed_deposit"),
    DIGITAL_CREDIT(-4, "digital_credit"),
    SUSPENSE_ACCOUNT(-3, "suspense_account"),
    SAVINGS_ACCOUNT(-2, "saving_account"),
    PAYTM_WALLET(0, "paytm_wallet"),
    FOOD_WALLET(2, "food_wallet"),
    GIFT_CARDS(3, "gift_wallet"),
    GIFT_VOUCHER(12, "gift_voucher"),
    TRANSIT(14, "transit_wallet"),
    TOLL(6, SFMiYa.URL_TYPE_TOLL),
    REMITTANCE(10, "Remittance Wallet"),
    FUEL_WALLET(9, "fuel_wallet"),
    ALLOWALANCE_WALLET(8, "allowance_wallet"),
    COMMUNICATION_WALLET(13, "communication_wallet"),
    LOYALTY_WALLET(11, "Loyalty Wallet"),
    LOYALTY_WALLET_TYPE_7(7, "Loyalty Wallet"),
    PAYTM_POSTPAID(20, "paytm_postpaid"),
    DIGITAL_GOLD(21, Ac.RFQ3AA8.GTM_DIGITAL_GOLD_VERTICAL_NAME),
    MERCHANT_PAYMENTS(-7, "merchant_payments"),
    EDC_PASSBOOK(-8, "edc_passbook"),
    PAYTM_MONEY(-9, "paytm_money");

    private final String walletName;
    private final Integer walletTypeInteger;

    PassbookType(Integer num, String str) {
        this.walletTypeInteger = num;
        this.walletName = str;
    }

    public int getValue() {
        return this.walletTypeInteger.intValue();
    }

    public String getWalletName() {
        return this.walletName;
    }
}
