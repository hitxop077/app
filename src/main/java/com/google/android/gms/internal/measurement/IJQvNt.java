package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class IJQvNt extends BcXKTU {
    public boolean aXYSYCVY;
    public ZIAa4n eLbhX59K;
    public String eszJ2B0a;
    public byte zDWsfFRp;

    @Override // com.google.android.gms.internal.measurement.BcXKTU
    public final BcXKTU aXYSYCVY(boolean z10) {
        this.zDWsfFRp = (byte) (this.zDWsfFRp | 1);
        return this;
    }

    @Override // com.google.android.gms.internal.measurement.BcXKTU
    public final AjKBk eLbhX59K() {
        if (this.zDWsfFRp == 3 && this.eszJ2B0a != null && this.eLbhX59K != null) {
            return new D4KLUvX(this.eszJ2B0a, this.aXYSYCVY, this.eLbhX59K);
        }
        StringBuilder sb2 = new StringBuilder();
        if (this.eszJ2B0a == null) {
            sb2.append(" fileOwner");
        }
        if ((this.zDWsfFRp & 1) == 0) {
            sb2.append(" hasDifferentDmaOwner");
        }
        if ((this.zDWsfFRp & 2) == 0) {
            sb2.append(" skipChecks");
        }
        if (this.eLbhX59K == null) {
            sb2.append(" filePurpose");
        }
        throw new IllegalStateException("Missing required properties:" + String.valueOf(sb2));
    }

    @Override // com.google.android.gms.internal.measurement.BcXKTU
    public final BcXKTU eszJ2B0a(ZIAa4n zIAa4n) {
        if (zIAa4n == null) {
            throw new NullPointerException("Null filePurpose");
        }
        this.eLbhX59K = zIAa4n;
        return this;
    }

    public final BcXKTU ivfTYNl(String str) {
        this.eszJ2B0a = str;
        return this;
    }

    @Override // com.google.android.gms.internal.measurement.BcXKTU
    public final BcXKTU zDWsfFRp(boolean z10) {
        this.aXYSYCVY = z10;
        this.zDWsfFRp = (byte) (this.zDWsfFRp | 2);
        return this;
    }
}
