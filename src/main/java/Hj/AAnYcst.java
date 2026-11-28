package Hj;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public enum AAnYcst {
    APPROVE("APPROVE"),
    DECLINE("DECLINE");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final String type;

    AAnYcst(String str) {
        this.type = str;
    }

    public static EnumEntries<AAnYcst> getEntries() {
        return $ENTRIES;
    }

    public final String getType() {
        return this.type;
    }
}
