package Mg;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public enum SFMiYa {
    ABOVE_ACCOUNT(0),
    BELOW_ACCOUNT(1),
    BELOW_SEARCH_BAR(2);

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final int value;

    SFMiYa(int i10) {
        this.value = i10;
    }

    public static EnumEntries<SFMiYa> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }
}
