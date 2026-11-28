package com.paytmbank.bankmt;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public enum GJpNs6 {
    PPBL_NB("ppbl_nb"),
    FUND_TRANSFER("fund_transfer"),
    MONEYTRANSFER_P2P("moneytransfer_p2p"),
    MONEYTRANSFER_P2M("moneytransfer_p2m"),
    POSTPAID("postpaid");


    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ EnumEntries f1193h = EnumEntriesKt.enumEntries(a());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f1194a;

    GJpNs6(String str) {
        this.f1194a = str;
    }

    public final String b() {
        return this.f1194a;
    }
}
