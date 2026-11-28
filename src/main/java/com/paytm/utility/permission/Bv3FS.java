package com.paytm.utility.permission;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public enum Bv3FS {
    GRANTED,
    DENIED_CAN_ASK,
    BLOCKED,
    NEVER_ASKED,
    UNAVAILABLE;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    public static EnumEntries<Bv3FS> getEntries() {
        return $ENTRIES;
    }
}
