package com.paytmbank.bankmt;

import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public enum Bv3FS {
    P2P("p2p"),
    P2B("p2b"),
    P2M(ScanNPayPaymentsConstants.PAYMENT_MODE_P2M),
    LOGIN("login");


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f947a;

    Bv3FS(String str) {
        this.f947a = str;
    }

    public String b() {
        return this.f947a;
    }
}
