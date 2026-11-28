package G3;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public enum RFQ3AA8 {
    KEY_P2P_V99_CATEGORY("to_mobile_recents"),
    SCANNER_CATEGORY("offline_payments_1"),
    KEY_TO_MOBILE_SUGGESTION_TABS("to_mobile_suggested_with_tabs"),
    KEY_TO_MOBILE_SUGGESTION_WITHOUT_TABS("to_mobile_suggested_without_tabs");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final String value;

    RFQ3AA8(String str) {
        this.value = str;
    }

    public static EnumEntries<RFQ3AA8> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }
}
