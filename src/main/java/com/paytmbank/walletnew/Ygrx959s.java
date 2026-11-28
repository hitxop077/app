package com.paytmbank.walletnew;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public enum Ygrx959s {
    PAYTM_BALANCE(1001),
    ADD_MONEY(1002),
    TRANSIT_CARD(1003),
    WALLET_INTEROP(1004);


    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ EnumEntries f3339g = EnumEntriesKt.enumEntries(a());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f3340a;

    Ygrx959s(int i10) {
        this.f3340a = i10;
    }

    public final int getViewType() {
        return this.f3340a;
    }
}
