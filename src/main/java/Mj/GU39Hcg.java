package Mj;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public enum GU39Hcg {
    ACTIVE("ACTIVE"),
    INACTIVE("INACTIVE"),
    DEREGISTER("DEREGISTER");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final String value;

    GU39Hcg(String str) {
        this.value = str;
    }

    public static EnumEntries<GU39Hcg> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }
}
