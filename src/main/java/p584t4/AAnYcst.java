package p584t4;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public enum AAnYcst {
    SUGGESTED_REMINDER(1),
    OPTED_REMINDER(2);

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final int type;

    AAnYcst(int i10) {
        this.type = i10;
    }

    public static EnumEntries<AAnYcst> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }
}
