package net.one97.paytm.nativesdk.transcation.view;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public enum TranscationStatus {
    TXN_SUCCESS(1),
    TXN_FAILURE(2),
    PENDING(3),
    UNKNOWN(4);

    private int status;

    TranscationStatus(int i10) {
        this.status = i10;
    }

    public int getStatus() {
        return this.status;
    }
}
