package net.one97.paytm.phoenix.util;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public enum MY3jR {
    BATCH("batch"),
    AID_BATCH("aid-batch"),
    SOLE("sole"),
    LOCAL_BATCH("local_batch");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final String sourceName;

    MY3jR(String str) {
        this.sourceName = str;
    }

    public static EnumEntries<MY3jR> getEntries() {
        return $ENTRIES;
    }

    public final String getSourceName() {
        return this.sourceName;
    }
}
