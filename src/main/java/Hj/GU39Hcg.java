package Hj;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public enum GU39Hcg {
    MONTHLY(0, "MONTHLY"),
    DAILY(1, "DAILY"),
    WEEKLY(2, "WEEKLY"),
    FORTNIGHTLY(3, "FORTNIGHTLY"),
    BIMONTHLY(4, "BIMONTHLY"),
    QUARTERLY(5, "QUARTERLY"),
    HALF_YEARLY(6, "HALFYEARLY"),
    YEARLY(7, "YEARLY");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final int index;
    private final String value;

    GU39Hcg(int i10, String str) {
        this.index = i10;
        this.value = str;
    }

    public static EnumEntries<GU39Hcg> getEntries() {
        return $ENTRIES;
    }

    public final int getIndex() {
        return this.index;
    }

    public final String getValue() {
        return this.value;
    }
}
