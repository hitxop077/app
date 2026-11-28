package com.paytm.android.pd.scanner.usecase;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public enum N1vNRFSd {
    ALLOW("allow"),
    DENY("deny"),
    DENY_AND_DONT_ASK_AGAIN("deny_and_dont_ask_again");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final String value;

    N1vNRFSd(String str) {
        this.value = str;
    }

    public static EnumEntries<N1vNRFSd> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }
}
