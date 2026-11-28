package Rj;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public enum MY3jR {
    SINGLE_BANK(1),
    MULTI_BANK(2);

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final int type;

    MY3jR(int i10) {
        this.type = i10;
    }

    public static EnumEntries<MY3jR> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }
}
