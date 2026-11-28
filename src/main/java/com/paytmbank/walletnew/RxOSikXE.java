package com.paytmbank.walletnew;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public enum RxOSikXE {
    PAYTM_BALANCE("paytm_balance"),
    ADD_MONEY("add_money"),
    TRANSIT_CARD("transit_card"),
    WALLET_INTEROP("wallet_interop");


    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ EnumEntries f2964g = EnumEntriesKt.enumEntries(a());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f2965a;

    RxOSikXE(String str) {
        this.f2965a = str;
    }

    public final String b() {
        return this.f2965a;
    }
}
