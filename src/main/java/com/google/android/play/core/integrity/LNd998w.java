package com.google.android.play.core.integrity;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class LNd998w extends XR9Xco {
    public long aXYSYCVY;
    public JQAVH eLbhX59K;
    public String eszJ2B0a;
    public byte zDWsfFRp;

    @Override // com.google.android.play.core.integrity.XR9Xco
    public final XR9Xco aXYSYCVY(long j10) {
        this.aXYSYCVY = j10;
        this.zDWsfFRp = (byte) 1;
        return this;
    }

    @Override // com.google.android.play.core.integrity.XR9Xco
    public final XR9Xco eLbhX59K(String str) {
        this.eszJ2B0a = str;
        return this;
    }

    @Override // com.google.android.play.core.integrity.XR9Xco
    public final XR9Xco eszJ2B0a(JQAVH jqavh) {
        this.eLbhX59K = jqavh;
        return this;
    }

    @Override // com.google.android.play.core.integrity.XR9Xco
    public final H8UuVVi zDWsfFRp() {
        String str;
        JQAVH jqavh;
        if (this.zDWsfFRp == 1 && (str = this.eszJ2B0a) != null && (jqavh = this.eLbhX59K) != null) {
            return new H8UuVVi(str, this.aXYSYCVY, jqavh);
        }
        StringBuilder sb2 = new StringBuilder();
        if (this.eszJ2B0a == null) {
            sb2.append(" token");
        }
        if (this.zDWsfFRp == 0) {
            sb2.append(" requestTokenSessionId");
        }
        if (this.eLbhX59K == null) {
            sb2.append(" integrityDialogWrapper");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb2.toString()));
    }
}
