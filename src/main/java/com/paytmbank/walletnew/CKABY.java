package com.paytmbank.walletnew;

import java.util.regex.Pattern;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public enum CKABY {
    UNKNOWN,
    VISA("^4[0-9]{12}(?:[0-9]{3}){0,2}$"),
    MASTERCARD("^(?:5[1-5]|2(?!2([01]|20)|7(2[1-9]|3))[2-7])\\d{14}$"),
    AMERICAN_EXPRESS("^3[47][0-9]{13}$"),
    DINERS_CLUB("^3(?:0[0-5]\\d|095|6\\d{0,2}|[89]\\d{2})\\d{12,15}$"),
    DISCOVER("^6(?:011|[45][0-9]{2})[0-9]{12}$"),
    JCB("^(?:2131|1800|35\\d{3})\\d{11}$"),
    MAESTRO("^(5018|5020|5038|6304|6759|6761|6763)[0-9]{8,15}$"),
    CHINA_UNION_PAY("^62[0-9]{14,17}$");


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Pattern f2258a;

    CKABY() {
        this.f2258a = null;
    }

    public static CKABY a(String str) {
        if (str == null || str.length() <= 0) {
            return UNKNOWN;
        }
        for (CKABY ckaby : values()) {
            Pattern pattern = ckaby.f2258a;
            if (pattern != null && pattern.matcher(str).matches()) {
                return ckaby;
            }
        }
        return UNKNOWN;
    }

    CKABY(String str) {
        this.f2258a = Pattern.compile(str);
    }
}
