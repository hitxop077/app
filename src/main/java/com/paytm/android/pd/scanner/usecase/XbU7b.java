package com.paytm.android.pd.scanner.usecase;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public enum XbU7b {
    GRANT_PERMISSION("grant_permission"),
    OPEN_SETTINGS("open_settings");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final String value;

    XbU7b(String str) {
        this.value = str;
    }

    public static EnumEntries<XbU7b> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }
}
