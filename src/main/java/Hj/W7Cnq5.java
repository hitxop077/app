package Hj;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public enum W7Cnq5 {
    RECURRING(0),
    ONE_TIME(1);

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final int index;

    W7Cnq5(int i10) {
        this.index = i10;
    }

    public static EnumEntries<W7Cnq5> getEntries() {
        return $ENTRIES;
    }

    public final int getIndex() {
        return this.index;
    }
}
