package com.paytm.android.pd.tomobile;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public enum N1vNRFSd {
    CHANNEL(1),
    CONTACT(2),
    LABEL(3),
    SHIMMER(4),
    PERMISSION_BANNER(5),
    PERMISSION_BANNER_BIG(6);

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final int type;

    N1vNRFSd(int i10) {
        this.type = i10;
    }

    public static EnumEntries<N1vNRFSd> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }
}
