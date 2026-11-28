package Hj;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public enum MY3jR {
    PENDING("PENDING"),
    SUCCESS("SUCCESS"),
    FAILURE("FAILURE");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final String type;

    MY3jR(String str) {
        this.type = str;
    }

    public static EnumEntries<MY3jR> getEntries() {
        return $ENTRIES;
    }

    public final String getType() {
        return this.type;
    }
}
