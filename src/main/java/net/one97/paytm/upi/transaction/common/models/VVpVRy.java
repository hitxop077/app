package net.one97.paytm.upi.transaction.common.models;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public enum VVpVRy {
    SUCCESS("SUCCESS"),
    PENDING("PENDING"),
    FAILURE("FAILURE"),
    PROCESSING("PROCESSING"),
    DEEMED("DEEMED");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final String value;

    VVpVRy(String str) {
        this.value = str;
    }

    public static EnumEntries<VVpVRy> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }
}
