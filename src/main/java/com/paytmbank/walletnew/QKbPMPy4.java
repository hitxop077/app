package com.paytmbank.walletnew;

import com.paytmbank.walletnew.passbook.PassbookHelper;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class QKbPMPy4 {
    public static QKbPMPy4 eszJ2B0a;

    public static QKbPMPy4 ivfTYNl() {
        if (eszJ2B0a == null) {
            eszJ2B0a = new QKbPMPy4();
        }
        return eszJ2B0a;
    }

    public final String aXYSYCVY(String str) {
        return PassbookHelper.getImplListener().getStringFromGTM(str);
    }

    public String eLbhX59K() {
        return aXYSYCVY("bankscope_client_id_android");
    }

    public String eszJ2B0a() {
        return aXYSYCVY("bank_scope_token_url");
    }

    public String zDWsfFRp() {
        return aXYSYCVY("bankscope_secret_key_android");
    }
}
