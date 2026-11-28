package com.paytm.android.pd.tomobile.entity;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public enum XbU7b {
    OAUTH("oauth"),
    PHONEBOOK("phonebook"),
    NONE("none");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final String source;

    XbU7b(String str) {
        this.source = str;
    }

    public static EnumEntries<XbU7b> getEntries() {
        return $ENTRIES;
    }

    public final String getSource() {
        return this.source;
    }
}
