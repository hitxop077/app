package Vd;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public enum VI3TfJlk {
    HIGH_PRIORITY("high"),
    MEDIUM_PRIORITY("medium"),
    LOW_PRIORITY("low");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final String status;

    VI3TfJlk(String str) {
        this.status = str;
    }

    public static EnumEntries<VI3TfJlk> getEntries() {
        return $ENTRIES;
    }

    public final String getStatus() {
        return this.status;
    }
}
