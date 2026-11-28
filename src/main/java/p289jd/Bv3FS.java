package p289jd;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public enum Bv3FS {
    SUCCESS("2", "Success"),
    FAILURE("1", "Failed"),
    PENDING("3", "Pending");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final String description;
    private final String key;

    Bv3FS(String str, String str2) {
        this.key = str;
        this.description = str2;
    }

    public static EnumEntries<Bv3FS> getEntries() {
        return $ENTRIES;
    }

    public final String getDescription() {
        return this.description;
    }

    public final String getKey() {
        return this.key;
    }
}
