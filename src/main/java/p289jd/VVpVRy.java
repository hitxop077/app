package p289jd;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public enum VVpVRy {
    TXN_INDICATOR_CREDIT("1"),
    TXN_INDICATOR_DEBIT("2");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final String indicator;

    VVpVRy(String str) {
        this.indicator = str;
    }

    public static EnumEntries<VVpVRy> getEntries() {
        return $ENTRIES;
    }

    public final String getIndicator() {
        return this.indicator;
    }
}
