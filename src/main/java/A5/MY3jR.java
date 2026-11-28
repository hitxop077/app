package A5;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public enum MY3jR {
    CHECK_EMU_KEYWORDS(1),
    CHECK_EMU_PATHS(2),
    CHECK_EMU_KNOWN_NUMBERS(3);

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final int value;

    MY3jR(int i10) {
        this.value = i10;
    }

    public static EnumEntries<MY3jR> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }
}
