package com.paytmbank.walletnew;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public enum FGEj4 {
    NEW(KOcix7AQ.wallet_passbook_text_new),
    ACTIVE(KOcix7AQ.wallet_passbook_active),
    INACTIVE(KOcix7AQ.wallet_passbook_inactive),
    SET_UP(KOcix7AQ.wallet_passbook_set_up),
    PENDING(KOcix7AQ.wallet_passbook_pass_pending),
    PAUSED(KOcix7AQ.wallet_passbook_paused);


    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ EnumEntries f2332i = EnumEntriesKt.enumEntries(a());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f2333a;

    FGEj4(int i10) {
        this.f2333a = i10;
    }

    public final int b() {
        return this.f2333a;
    }
}
