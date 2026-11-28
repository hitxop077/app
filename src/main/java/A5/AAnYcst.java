package A5;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public enum AAnYcst {
    CHECK_APP_DEBUGGABLE(1);

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final int value;

    AAnYcst(int i10) {
        this.value = i10;
    }

    public static EnumEntries<AAnYcst> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }
}
