package net.one97.paytm.passbook.v2.home.ui;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public enum PNhZ1c {
    NONE(0),
    TOTAL_BALANCE(1),
    TOTAL_COUNT(2);

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final int value;

    PNhZ1c(int i10) {
        this.value = i10;
    }

    public static EnumEntries<PNhZ1c> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }
}
