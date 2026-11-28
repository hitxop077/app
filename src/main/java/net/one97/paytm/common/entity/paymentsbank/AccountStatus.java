package net.one97.paytm.common.entity.paymentsbank;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public enum AccountStatus {
    DEFAULT(0),
    NOT_APPLIED(1),
    PROCESSING(2),
    ISSUED(3);

    private int numVal;

    AccountStatus(int i10) {
        this.numVal = i10;
    }

    public int getNumVal() {
        return this.numVal;
    }
}
