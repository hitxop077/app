package com.paytm.android.pd.scanner.usecase;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public enum Gyx10a {
    PaytmQr("paytm_qr"),
    ThirdPartyQr("3p_qr");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final String value;

    Gyx10a(String str) {
        this.value = str;
    }

    public static EnumEntries<Gyx10a> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }
}
