package com.paytmbank.walletnew;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public enum Ojk7cd {
    NO_CARD(0),
    BHIM_UPI(1),
    DEBIT_CARD(2),
    WALLET(3),
    FD(4),
    OTHER_BANKS(5),
    GOLD(6),
    NET_BANKING(7),
    CREDIT_CARD(8),
    PPB(9),
    PAYMENT_ITEM_TYPE_UPI(10),
    PAYMENT_ITEM_TYPE_DC(11),
    PAYMENT_ITEM_TYPE_CC(12);


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f2776a;

    Ojk7cd(int i10) {
        this.f2776a = i10;
    }

    public int b() {
        return this.f2776a;
    }
}
