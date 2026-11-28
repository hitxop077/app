package p217h2;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public enum FsJiNjAN {
    HIDE_FOR_ALL(0),
    SHOW_FOR_CREATOR(1),
    SHOW_FOR_NON_CREATORS(2),
    SHOW_FOR_ALL(3);

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final int value;

    FsJiNjAN(int i10) {
        this.value = i10;
    }

    public static EnumEntries<FsJiNjAN> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }
}
