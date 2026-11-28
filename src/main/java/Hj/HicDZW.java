package Hj;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public enum HicDZW {
    ON(0, "ON"),
    BEFORE(1, "BEFORE"),
    AFTER(2, "AFTER");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final int index;
    private final String value;

    HicDZW(int i10, String str) {
        this.index = i10;
        this.value = str;
    }

    public static EnumEntries<HicDZW> getEntries() {
        return $ENTRIES;
    }

    public final int getIndex() {
        return this.index;
    }

    public final String getValue() {
        return this.value;
    }
}
