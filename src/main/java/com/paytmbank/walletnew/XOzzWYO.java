package com.paytmbank.walletnew;

import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public enum XOzzWYO {
    P2P("p2p"),
    P2B("p2b"),
    P2M(ScanNPayPaymentsConstants.PAYMENT_MODE_P2M),
    LOGIN("login");


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f3290a;

    XOzzWYO(String str) {
        this.f3290a = str;
    }

    public String b() {
        return this.f3290a;
    }
}
