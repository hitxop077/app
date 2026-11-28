package com.paytm.utility.pds.eventflux;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public enum GU39Hcg {
    POPUP_SHOW_EVENT(8000),
    POPUP_DISCARD_EVENT(8002),
    POPUP_FORCE_CLOSE_EVENT(8003),
    POPUP_REQUEST_REJECTED_EVENT(8004);

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final int value;

    GU39Hcg(int i10) {
        this.value = i10;
    }

    public static EnumEntries<GU39Hcg> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }
}
