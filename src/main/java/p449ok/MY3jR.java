package p449ok;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public enum MY3jR {
    H5_TYPE1("0"),
    H5_TYPE2("INT-1749"),
    H5_TYPE3("INT-1758");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final String responseCode;

    MY3jR(String str) {
        this.responseCode = str;
    }

    public static EnumEntries<MY3jR> getEntries() {
        return $ENTRIES;
    }

    public final String getResponseCode() {
        return this.responseCode;
    }
}
