package com.paytmbank.walletnew.passbook.utility;

import Ac.RFQ3AA8;
import com.paytmbank.walletnew.passbook.beans.CJRSubWallet;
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
    TRANSIT_WALLET(14, "transit_wallet"),
    GIFT_CARDS(3, "gift_cards"),
    GIFT_VOUCHER(12, "gift_voucher"),
    TOLL(6, SFMiYa.URL_TYPE_TOLL),
    REMITTANCE(10, "Remittance Wallet"),
    FUEL_WALLET(9, "Fuel Wallet"),
    ALLOWALANCE_WALLET(8, "Allowance Wallet"),
    COMMUNICATION_WALLET(13, "Communication Wallet"),
    LOYALTY_WALLET(11, "Loyalty Wallet"),
    LOYALTY_WALLET_TYPE_7(7, "Loyalty Wallet"),
    PAYTM_FIRST_GAMES_WALLET(7, "PaytmFirstGames.com Bonus"),
    PAYTM_POSTPAID(20, "paytm_postpaid"),
    DIGITAL_GOLD(21, RFQ3AA8.GTM_DIGITAL_GOLD_VERTICAL_NAME),
    MERCHANT_PAYMENTS(-7, "merchant_payments"),
    PAYTM_MONEY(-9, "paytm_money"),
    CREDIT_CARD(-30, "credit_card"),
    ICA_CURRENT_ACCOUNT(100, "current_account"),
    ICA_FIXED_DEPOSIT(101, "current_account_fd"),
    PAYTM_COINS(102, "paytm_coins"),
    WALLET_PFG(110, "Paytm First Games\nBalance");

    private final String walletName;
    private final Integer walletTypeInteger;

    PassbookType(Integer num, String str) {
        this.walletTypeInteger = num;
        this.walletName = str;
    }

    public static PassbookType getPassbookTypeByWalletType(CJRSubWallet cJRSubWallet) {
        int mSubWalletType = cJRSubWallet.getMSubWalletType();
        PassbookType passbookType = UPI;
        if (mSubWalletType == passbookType.walletTypeInteger.intValue()) {
            return passbookType;
        }
        PassbookType passbookType2 = FIXED_DEPOSIT;
        if (mSubWalletType == passbookType2.walletTypeInteger.intValue()) {
            return passbookType2;
        }
        PassbookType passbookType3 = DIGITAL_CREDIT;
        if (mSubWalletType == passbookType3.walletTypeInteger.intValue()) {
            return passbookType3;
        }
        PassbookType passbookType4 = SUSPENSE_ACCOUNT;
        if (mSubWalletType == passbookType4.walletTypeInteger.intValue()) {
            return passbookType4;
        }
        PassbookType passbookType5 = SAVINGS_ACCOUNT;
        if (mSubWalletType == passbookType5.walletTypeInteger.intValue()) {
            return passbookType5;
        }
        PassbookType passbookType6 = PAYTM_WALLET;
        if (mSubWalletType == passbookType6.walletTypeInteger.intValue()) {
            return passbookType6;
        }
        PassbookType passbookType7 = FOOD_WALLET;
        if (mSubWalletType == passbookType7.walletTypeInteger.intValue()) {
            return passbookType7;
        }
        PassbookType passbookType8 = GIFT_CARDS;
        if (mSubWalletType == passbookType8.walletTypeInteger.intValue()) {
            return passbookType8;
        }
        PassbookType passbookType9 = GIFT_VOUCHER;
        if (mSubWalletType == passbookType9.walletTypeInteger.intValue()) {
            return passbookType9;
        }
        PassbookType passbookType10 = TOLL;
        if (mSubWalletType == passbookType10.walletTypeInteger.intValue()) {
            return passbookType10;
        }
        PassbookType passbookType11 = REMITTANCE;
        if (mSubWalletType == passbookType11.walletTypeInteger.intValue()) {
            return passbookType11;
        }
        PassbookType passbookType12 = FUEL_WALLET;
        if (mSubWalletType == passbookType12.walletTypeInteger.intValue()) {
            return passbookType12;
        }
        PassbookType passbookType13 = ALLOWALANCE_WALLET;
        if (mSubWalletType == passbookType13.walletTypeInteger.intValue()) {
            return passbookType13;
        }
        PassbookType passbookType14 = COMMUNICATION_WALLET;
        if (mSubWalletType == passbookType14.walletTypeInteger.intValue()) {
            return passbookType14;
        }
        PassbookType passbookType15 = LOYALTY_WALLET;
        if (mSubWalletType == passbookType15.walletTypeInteger.intValue()) {
            return passbookType15;
        }
        PassbookType passbookType16 = LOYALTY_WALLET_TYPE_7;
        if (mSubWalletType == passbookType16.walletTypeInteger.intValue()) {
            return passbookType16;
        }
        PassbookType passbookType17 = PAYTM_POSTPAID;
        if (mSubWalletType == passbookType17.walletTypeInteger.intValue()) {
            return passbookType17;
        }
        PassbookType passbookType18 = DIGITAL_GOLD;
        if (mSubWalletType == passbookType18.walletTypeInteger.intValue()) {
            return passbookType18;
        }
        PassbookType passbookType19 = MERCHANT_PAYMENTS;
        if (mSubWalletType == passbookType19.walletTypeInteger.intValue()) {
            return passbookType19;
        }
        PassbookType passbookType20 = PAYTM_MONEY;
        if (mSubWalletType == passbookType20.walletTypeInteger.intValue()) {
            return passbookType20;
        }
        PassbookType passbookType21 = CREDIT_CARD;
        if (mSubWalletType == passbookType21.walletTypeInteger.intValue()) {
            return passbookType21;
        }
        PassbookType passbookType22 = PAYTM_COINS;
        if (mSubWalletType == passbookType22.walletTypeInteger.intValue()) {
            return passbookType22;
        }
        return null;
    }

    public int getValue() {
        return this.walletTypeInteger.intValue();
    }

    public String getWalletName() {
        return this.walletName;
    }
}
