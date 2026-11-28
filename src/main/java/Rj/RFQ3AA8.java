package Rj;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public enum RFQ3AA8 {
    MBL_BOTTOM("mblBottomSheet"),
    BENEFITS("benefits"),
    CONGRATULATIONS("congratulations"),
    EBD_LAP_BOTTOM("ebdLapBottom"),
    LAP_BOTTOM("lapBottom"),
    AOTP_DEBIT_CARD_SELECTION("aotpDebitCardSelection"),
    AOTP_DETAILS("aotpDetails"),
    DEBIT_CARD_DETAILS("debitCardDetails");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final String displayName;

    RFQ3AA8(String str) {
        this.displayName = str;
    }

    public static EnumEntries<RFQ3AA8> getEntries() {
        return $ENTRIES;
    }

    public final String getDisplayName() {
        return this.displayName;
    }
}
