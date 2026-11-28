package Hd;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public enum RFQ3AA8 {
    MALFORMED,
    NON_HTTPS_SCHEME,
    USER_INFO_PRESENT,
    EXPLICIT_PORT,
    EMPTY_HOST,
    HOST_NOT_ALLOWED,
    NESTED_HOST_NOT_ALLOWED,
    EMPTY_ALLOWLIST;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    public static EnumEntries<RFQ3AA8> getEntries() {
        return $ENTRIES;
    }
}
