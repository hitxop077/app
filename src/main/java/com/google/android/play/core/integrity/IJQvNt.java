package com.google.android.play.core.integrity;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class IJQvNt extends RFQ3AA8.MY3jR {
    public final int aXYSYCVY;
    public final long eszJ2B0a;

    public /* synthetic */ IJQvNt(long j10, int i10, String str, CuakH3s9 cuakH3s9) {
        this.eszJ2B0a = j10;
        this.aXYSYCVY = i10;
    }

    @Override // com.google.android.play.core.integrity.RFQ3AA8.MY3jR
    public final long aXYSYCVY() {
        return this.eszJ2B0a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof RFQ3AA8.MY3jR) {
            RFQ3AA8.MY3jR mY3jR = (RFQ3AA8.MY3jR) obj;
            if (this.eszJ2B0a == mY3jR.aXYSYCVY() && this.aXYSYCVY == mY3jR.eszJ2B0a()) {
                mY3jR.zDWsfFRp();
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.play.core.integrity.RFQ3AA8.MY3jR
    public final int eszJ2B0a() {
        return this.aXYSYCVY;
    }

    public final int hashCode() {
        long j10 = this.eszJ2B0a;
        return (((((int) (j10 ^ (j10 >>> 32))) ^ 1000003) * 1000003) ^ this.aXYSYCVY) * 1000003;
    }

    public final String toString() {
        return "PrepareIntegrityTokenRequest{cloudProjectNumber=" + this.eszJ2B0a + ", webViewRequestMode=" + this.aXYSYCVY + ", sessionId=null}";
    }

    @Override // com.google.android.play.core.integrity.RFQ3AA8.MY3jR
    public final String zDWsfFRp() {
        return null;
    }
}
