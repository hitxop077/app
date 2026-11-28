package com.paytm.android.chat.usecase;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public enum MY3jR {
    MAKE_ADMIN("MAKE_ADMIN"),
    REMOVE("REMOVE"),
    DISMISS_AS_ADMIN("DISMISS_ADMIN"),
    EXIT_GROUP("EXIT"),
    RENAME_GROUP("RENAME"),
    INVITE_VIA_LINK("INVITE_VIA_LINK"),
    UPDATE_INVITE_URL("UPDATE_INVITE_URL");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final String operation;

    MY3jR(String str) {
        this.operation = str;
    }

    public static EnumEntries<MY3jR> getEntries() {
        return $ENTRIES;
    }

    public final String getOperation() {
        return this.operation;
    }
}
