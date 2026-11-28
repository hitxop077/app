package com.paytm.android.pd.tomobile;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public enum LNd998w {
    PHONEBOOK(1),
    TRANSFER_BENEFICIARY(2),
    BENEFICIARY(3),
    ALL(4),
    BEN_PHONE_TYPE(5),
    GLOBAL_SEARCH_TYPE(6),
    GROUPED_SEARCH_TYPE(7),
    GROUPED_UNGROUPED_BENEFICIARY(8),
    CUST_ID(9),
    UPI_BENEFICIARY(10),
    FILTERED_BANK_BENEFICIARY(11),
    FILTERED_UPI_BENEFICIARY(12),
    RECENT_BENEFICIARY(13),
    PAY_RECENTS_WITH_PHONEBOOK(14),
    CHAT_CHANNEL_ALL(15),
    FILTERED_CHAT_CHANNEL(16);

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private int type;

    LNd998w(int i10) {
        this.type = i10;
    }

    public static EnumEntries<LNd998w> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public final void setType(int i10) {
        this.type = i10;
    }
}
