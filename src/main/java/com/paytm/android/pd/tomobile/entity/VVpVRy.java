package com.paytm.android.pd.tomobile.entity;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public enum VVpVRy {
    CUSTOMER_ID(1),
    BANK_ACCOUNT(2),
    MOBILE_NUMBER(3),
    VPA(4),
    MID(5);

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private int mode;

    VVpVRy(int i10) {
        this.mode = i10;
    }

    public static EnumEntries<VVpVRy> getEntries() {
        return $ENTRIES;
    }

    public final int getMode() {
        return this.mode;
    }

    public final void setMode(int i10) {
        this.mode = i10;
    }
}
