package com.paytmbank.bankmt;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public enum HUx1xD {
    WALLET_TXN(SDKConstants.WALLET_SCOPE_BANK_AUTH),
    BANK_TXN("bank_txn");


    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ EnumEntries f1207e = EnumEntriesKt.enumEntries(a());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f1208a;

    HUx1xD(String str) {
        this.f1208a = str;
    }

    public final String b() {
        return this.f1208a;
    }
}
