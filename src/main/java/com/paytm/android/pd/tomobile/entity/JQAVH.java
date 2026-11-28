package com.paytm.android.pd.tomobile.entity;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public enum JQAVH {
    CHANNEL(1),
    CONTACT(2),
    LABEL(3),
    SHIMMER(4),
    PERMISSION_BANNER(5);

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final int type;

    JQAVH(int i10) {
        this.type = i10;
    }

    public static EnumEntries<JQAVH> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }
}
