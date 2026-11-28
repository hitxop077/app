package com.google.android.play.core.integrity;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class Q5YIo extends RFQ3AA8.MY3jR.AbstractC0862MY3jR {
    public int aXYSYCVY;
    public byte eLbhX59K;
    public long eszJ2B0a;

    @Override // com.google.android.play.core.integrity.RFQ3AA8.MY3jR.AbstractC0862MY3jR
    public final RFQ3AA8.MY3jR.AbstractC0862MY3jR aXYSYCVY(long j10) {
        this.eszJ2B0a = j10;
        this.eLbhX59K = (byte) (this.eLbhX59K | 1);
        return this;
    }

    public final RFQ3AA8.MY3jR.AbstractC0862MY3jR eLbhX59K(int i10) {
        this.aXYSYCVY = i10;
        this.eLbhX59K = (byte) (this.eLbhX59K | 2);
        return this;
    }

    @Override // com.google.android.play.core.integrity.RFQ3AA8.MY3jR.AbstractC0862MY3jR
    public final RFQ3AA8.MY3jR eszJ2B0a() {
        if (this.eLbhX59K == 3) {
            return new IJQvNt(this.eszJ2B0a, this.aXYSYCVY, null, null);
        }
        StringBuilder sb2 = new StringBuilder();
        if ((this.eLbhX59K & 1) == 0) {
            sb2.append(" cloudProjectNumber");
        }
        if ((this.eLbhX59K & 2) == 0) {
            sb2.append(" webViewRequestMode");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb2.toString()));
    }
}
