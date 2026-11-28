package net.one97.paytm.utils;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public enum MY3jR {
    DEFAULT(0),
    NOT_APPLIED(1),
    PROCESSING(2),
    ISSUED(3);

    private int numVal;

    MY3jR(int i10) {
        this.numVal = i10;
    }

    public int getNumVal() {
        return this.numVal;
    }
}
