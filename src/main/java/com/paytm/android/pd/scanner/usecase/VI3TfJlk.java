package com.paytm.android.pd.scanner.usecase;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public enum VI3TfJlk {
    NORMAL("normal"),
    FALLBACK("fallback"),
    NO_ANIMATION("no_animation");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final String value;

    VI3TfJlk(String str) {
        this.value = str;
    }

    public static EnumEntries<VI3TfJlk> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }
}
