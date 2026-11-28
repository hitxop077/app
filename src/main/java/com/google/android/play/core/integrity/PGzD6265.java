package com.google.android.play.core.integrity;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class PGzD6265 extends ZQB7k {
    public long aXYSYCVY;
    public JQAVH eLbhX59K;
    public String eszJ2B0a;
    public byte zDWsfFRp;

    @Override // com.google.android.play.core.integrity.ZQB7k
    public final ZQB7k aXYSYCVY(long j10) {
        this.aXYSYCVY = j10;
        this.zDWsfFRp = (byte) 1;
        return this;
    }

    @Override // com.google.android.play.core.integrity.ZQB7k
    public final ZQB7k eLbhX59K(String str) {
        if (str == null) {
            throw new NullPointerException("Null token");
        }
        this.eszJ2B0a = str;
        return this;
    }

    @Override // com.google.android.play.core.integrity.ZQB7k
    public final ZQB7k eszJ2B0a(JQAVH jqavh) {
        this.eLbhX59K = jqavh;
        return this;
    }

    @Override // com.google.android.play.core.integrity.ZQB7k
    public final AL02fFI zDWsfFRp() {
        String str;
        JQAVH jqavh;
        if (this.zDWsfFRp == 1 && (str = this.eszJ2B0a) != null && (jqavh = this.eLbhX59K) != null) {
            return new AL02fFI(str, this.aXYSYCVY, jqavh);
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
