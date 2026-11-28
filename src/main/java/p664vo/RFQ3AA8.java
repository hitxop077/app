package p664vo;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public enum RFQ3AA8 {
    CUSTOMER_ID(1),
    BANK_ACCOUNT(2),
    MOBILE_NUMBER(3),
    VPA(4),
    MID(5),
    CUSTOMER_ID_AND_VPA(6);

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private int mode;

    RFQ3AA8(int i10) {
        this.mode = i10;
    }

    public static EnumEntries<RFQ3AA8> getEntries() {
        return $ENTRIES;
    }

    public final int getMode() {
        return this.mode;
    }

    public final void setMode(int i10) {
        this.mode = i10;
    }
}
