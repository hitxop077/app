package p141ei;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public enum RFQ3AA8 {
    ALL_SELF(0),
    CREDIT(1),
    DEBIT(2);

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final int value;

    RFQ3AA8(int i10) {
        this.value = i10;
    }

    public static EnumEntries<RFQ3AA8> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }
}
