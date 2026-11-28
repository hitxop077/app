package Ef;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public enum Lx1jI {
    SUCCESS("SUCCESS"),
    PENDING("PENDING"),
    FAILURE("FAILURE"),
    PROCESSING("PROCESSING"),
    DEEMED("DEEMED");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final String value;

    Lx1jI(String str) {
        this.value = str;
    }

    public static EnumEntries<Lx1jI> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }
}
