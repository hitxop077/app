package Hj;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public enum XbU7b {
    RECURRING("SUBSCRIPTION"),
    ONE_TIME("OTM"),
    ASBA("ASBA");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final String bankFilterType;

    XbU7b(String str) {
        this.bankFilterType = str;
    }

    public static EnumEntries<XbU7b> getEntries() {
        return $ENTRIES;
    }

    public final String getBankFilterType() {
        return this.bankFilterType;
    }
}
