package com.paytmbank.walletnew;

import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import com.paytmbank.walletnew.walletaddmoney.newdesign.utility.CJRWalletConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public enum VTg4Z0fL {
    PAYTM_BASIC_WALLET("PAYTM_BASIC_WALLET", "Basic"),
    PAYTM_MIN_KYC_LOCKED("PAYTM_MIN_KYC_LOCKED", "Min Kyc With Credit Freeze"),
    PAYTM_MIN_KYC("PAYTM_MIN_KYC", "Min Kyc"),
    PAYTM_MIN_KYC_EXPIRED("PAYTM_MIN_KYC_EXPIRED", CJRConstants.MIN_KYC_EXPIRED),
    PAYTM_ADHAAR_OTP_KYC("PAYTM_ADHAAR_OTP_KYC", "Adhaar OTP Kyc"),
    PAYTM_ADHAAR_OTP_KYC_EXPIRED("PAYTM_ADHAAR_OTP_KYC_EXPIRED", CJRConstants.PAYTM_ADHAAR_OTP_KYC_EXPIRED),
    PAYTM_PRIME_WALLET(CJRWalletConstants.PAYTM_PRIME_WALLET, p497q7.SFMiYa.FS_NAME_INSURANCE),
    PAYTM_PRIMITIVE("PAYTM_PRIMITIVE", "Primitive Account"),
    PAYTM_CLOSED("PAYTM_CLOSED", "Closed Account");


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f3220a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f3221b;

    VTg4Z0fL(String str, String str2) {
        this.f3220a = str;
        this.f3221b = str2;
    }

    public String b() {
        return this.f3221b;
    }

    public String c() {
        return this.f3220a;
    }
}
