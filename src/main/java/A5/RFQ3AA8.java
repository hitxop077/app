package A5;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public enum RFQ3AA8 {
    CHECK_MAGISK_BINARY(1),
    CHECK_ROOT_NATIVE(2),
    CHECK_SU_EXISTS(3),
    DANGEROUS_PROPS(4),
    DETECT_TEST_KEYS(5),
    KNOWN_DANGEROUS_APPS(6),
    KNOWN_ROOT_CLOAKING_PACKAGES(7),
    KNOWN_ROOT_PACKAGES(8),
    CHECK_WRITABLE_PATHS(9),
    CHECK_SU_PATHS(10),
    CHECK_MAGISK_HIDE(11),
    CHECK_HIDE_MY_APP_MODULE(12);

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final int value;

    RFQ3AA8(int i10) {
        this.value = i10;
    }

    public static EnumEntries<RFQ3AA8> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }
}
