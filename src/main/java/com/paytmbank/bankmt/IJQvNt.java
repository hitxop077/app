package com.paytmbank.bankmt;

import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.oauth.utils.Oyh.RMYshdd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class IJQvNt {
    public static final IJQvNt eszJ2B0a = new IJQvNt();

    public final String eszJ2B0a(String str) {
        if (str == null) {
            return SDKConstants.SOMETHING_WENT_WRONG_HARD_CODED_FAIL_SAFE;
        }
        switch (str.hashCode()) {
            case -2074191575:
                return !str.equals("PAYTM_BASIC_PLUS") ? SDKConstants.SOMETHING_WENT_WRONG_HARD_CODED_FAIL_SAFE : "Please complete your KYC on wallet homepage to avail this service.";
            case -2004957431:
                return !str.equals("PAYTM_PRIMITIVE") ? SDKConstants.SOMETHING_WENT_WRONG_HARD_CODED_FAIL_SAFE : "You don't have an active wallet.";
            case -1977374527:
                return !str.equals(RMYshdd.UtsRzPIZQQWT) ? SDKConstants.SOMETHING_WENT_WRONG_HARD_CODED_FAIL_SAFE : "You don't have an active wallet.";
            case -1686223585:
                return !str.equals("PAYTM_MIN_KYC_LOCKED") ? SDKConstants.SOMETHING_WENT_WRONG_HARD_CODED_FAIL_SAFE : "You cannot transfer to wallet";
            case -243305528:
                return !str.equals("PAYTM_BASIC_WALLET") ? SDKConstants.SOMETHING_WENT_WRONG_HARD_CODED_FAIL_SAFE : "Please complete your KYC on wallet homepage to avail this service.";
            case 543498858:
                return !str.equals("PAYTM_CLOSED") ? SDKConstants.SOMETHING_WENT_WRONG_HARD_CODED_FAIL_SAFE : "You don't have an active wallet.";
            case 1386848102:
                return !str.equals("PAYTM_BASIC_PLUS_CASH_LOADING") ? SDKConstants.SOMETHING_WENT_WRONG_HARD_CODED_FAIL_SAFE : "Please complete your KYC on wallet homepage to avail this service.";
            case 1913706384:
                return !str.equals("PAYTM_MIN_KYC_EXPIRED") ? SDKConstants.SOMETHING_WENT_WRONG_HARD_CODED_FAIL_SAFE : "You cannot transfer to wallet";
            case 2050888819:
                return !str.equals("PAYTM_ADHAAR_OTP_KYC_EXPIRED") ? SDKConstants.SOMETHING_WENT_WRONG_HARD_CODED_FAIL_SAFE : "You cannot transfer to wallet";
            default:
                return SDKConstants.SOMETHING_WENT_WRONG_HARD_CODED_FAIL_SAFE;
        }
    }
}
