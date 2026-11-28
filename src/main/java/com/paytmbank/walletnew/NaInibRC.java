package com.paytmbank.walletnew;

import android.text.TextUtils;
import com.paytmbank.walletnew.passbook.PassbookHelper;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import com.paytmbank.walletnew.utilitycommon.AddMoneyGTMConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class NaInibRC {
    public static volatile NaInibRC eszJ2B0a;

    public static NaInibRC rjljd6i() {
        if (eszJ2B0a == null) {
            synchronized (NaInibRC.class.getName()) {
                try {
                    if (eszJ2B0a == null) {
                        eszJ2B0a = new NaInibRC();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return eszJ2B0a;
    }

    public String aXYSYCVY(String str) {
        return PassbookHelper.getImplListener().getStringFromGTM("searchUserTransactionHistoryUrl", str);
    }

    public String bsO5Vo() {
        return PassbookHelper.getImplListener().getStringFromGTM("pb_login_token_encryption_secret_key", "CinPmdLgQYZgPBXv");
    }

    public String c1pvtY() {
        return AddMoneyGTMConstants.BANK_PASSBOOK_USER_TRANSACTION_HISTORY_URL;
    }

    public String dUI84() {
        return PassbookHelper.getImplListener().getStringFromGTM("getUnClaimedGiftCardList", AddMoneyGTMConstants.GIFT_VOUCHER_STATUS_LIST);
    }

    public String eImdmIyv() {
        return PassbookHelper.getImplListener().getStringFromGTM("passbook_walletStatementDeeplink", Wgo6ZTRg.eszJ2B0a.uTIfLNK0());
    }

    public String eLbhX59K() {
        return PassbookHelper.getImplListener().getStringFromGTM("passAutomaticAddMoneyDeeplink", "paytmmp://cash_wallet?featuretype=add_money&tab=automatic_add_money");
    }

    public String eszJ2B0a() {
        return PassbookHelper.getImplListener().getStringFromGTM("getAllpassbookTransactionTagURL", AddMoneyGTMConstants.BANK_PASSBOOK_TRANSACTION_TAG_URL);
    }

    public String ivfTYNl() {
        String stringFromGTM = PassbookHelper.getImplListener().getStringFromGTM(CJRConstants.GTM_KEY_CST_WALLET_PASSBOOK_STATEMENT_URL);
        return TextUtils.isEmpty(stringFromGTM) ? "paytmmp://csttree?featuretype=cst_issue&formId=7&freshwork=1&entryPoint=Wallet&client=BANK" : stringFromGTM;
    }

    public String jAM6dcNA() {
        return PassbookHelper.getImplListener().getStringFromGTM("fetch_payment_bank_balance_new_URL");
    }

    public boolean mK94T() {
        return PassbookHelper.getImplListener().getBooleanFromGTM("passbook_walletStatementDeeplinkEnabled", false);
    }

    public int mTWLV() {
        return PassbookHelper.getImplListener().getIntFromGTM("passbookCacheRolloutPercentageV6", 0);
    }

    public String n84TFkA9() {
        return PassbookHelper.getImplListener().getStringFromGTM("passSendMoneyToBankDeeplink", "paytmmp://cash_wallet?featuretype=send_money_bank&source=Passbook");
    }

    public String oZ7qYn() {
        return PassbookHelper.getImplListener().getStringFromGTM("giftVoucherTitle");
    }

    public String osx7Pl0E() {
        String stringFromGTM = PassbookHelper.getImplListener().getStringFromGTM("getYearlyPDF");
        return TextUtils.isEmpty(stringFromGTM) ? "https://trust.paytmbank.com/service/getYearlyPDF" : stringFromGTM;
    }

    public String oyaOvpOs() {
        return PassbookHelper.getImplListener().getStringFromGTM("getSavePassbookTransactionTagURL", AddMoneyGTMConstants.BANK_PASSBOOK_SAVE_TRANSACTION_TAG_URL);
    }

    public String q1ORKN() {
        return PassbookHelper.getImplListener().getStringFromGTM("PbPaytmCashLedger", AddMoneyGTMConstants.BANK_LEDGER_URL_V2);
    }

    public String qLLw0g() {
        return PassbookHelper.getImplListener().getStringFromGTM("PaytmCashLedger", AddMoneyGTMConstants.BANK_LEDGER_URL);
    }

    public boolean rJCQt16() {
        return PassbookHelper.getImplListener().getBooleanFromGTM("isPassbookClosingBalanceEnable", false);
    }

    public String rtsRj() {
        return PassbookHelper.getImplListener().getStringFromGTM("pp_accounts_v3_url");
    }

    public String sMxPLer() {
        return PassbookHelper.getImplListener().getStringFromGTM("tollTxnHistory", AddMoneyGTMConstants.BANK_PASSBOOK_TOLL_HISTORY_URL);
    }

    public String uTIfLNK0() {
        return PassbookHelper.getImplListener().getStringFromGTM("loyaltyPointTitle");
    }

    public int uYRSwDm() {
        return PassbookHelper.getImplListener().getIntFromGTM("passbookMerchantRolloutPercentage", 0);
    }

    public String yxejkub() {
        return PassbookHelper.getImplListener().getStringFromGTM("ppb_get_fin_product");
    }

    public String zDWsfFRp() {
        return PassbookHelper.getImplListener().getStringFromGTM("check_user_balance_service", "https://trust.paytmbank.com/service/checkUserBalance");
    }

    public Integer zPJpxWz() {
        return Integer.valueOf(PassbookHelper.getImplListener().getIntFromGTM("wallet_landing_page_content_horizontal_margin", 8));
    }
}
