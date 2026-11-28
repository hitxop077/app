package com.paytmbank.bankmt;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public enum RFQ3AA8 {
    PAY(1),
    MONEY_TRANSFER(2),
    MONEY_TRANSFER_VIEW_ALL(3),
    CONTACT_ONLY_WITH_RESULT(6),
    SEND_MONEY_TO_MOBILE(7),
    SEND_MONEY_TO_CONTACT(9),
    MONEY_TRANSFER_GROUPED_SEARCH(11),
    WALLET_POST_TXN(14),
    PAYTM_HOME(15),
    SCAN_SEARCH_SCREEN(16),
    SEARCH_CONTACT_SCREEN(17),
    SAVED_BANK_SCREEN(18);


    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final /* synthetic */ EnumEntries f1399o = EnumEntriesKt.enumEntries(a());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f1400a;

    RFQ3AA8(int i10) {
        this.f1400a = i10;
    }

    public final int b() {
        return this.f1400a;
    }
}
