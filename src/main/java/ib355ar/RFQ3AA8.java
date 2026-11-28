package ib355ar;

import com.google.android.play.core.install.InstallState;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class RFQ3AA8 extends InstallState {
    public final long aXYSYCVY;
    public final long eLbhX59K;
    public final int eszJ2B0a;
    public final String ivfTYNl;
    public final int zDWsfFRp;

    public RFQ3AA8(int i10, long j10, long j11, int i11, String str) {
        this.eszJ2B0a = i10;
        this.aXYSYCVY = j10;
        this.eLbhX59K = j11;
        this.zDWsfFRp = i11;
        if (str == null) {
            throw new NullPointerException("Null packageName");
        }
        this.ivfTYNl = str;
    }

    @Override // com.google.android.play.core.install.InstallState
    public final int aXYSYCVY() {
        return this.zDWsfFRp;
    }

    @Override // com.google.android.play.core.install.InstallState
    public final int eLbhX59K() {
        return this.eszJ2B0a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof InstallState) {
            InstallState installState = (InstallState) obj;
            if (this.eszJ2B0a == installState.eLbhX59K() && this.aXYSYCVY == installState.eszJ2B0a() && this.eLbhX59K == installState.ivfTYNl() && this.zDWsfFRp == installState.aXYSYCVY() && this.ivfTYNl.equals(installState.zDWsfFRp())) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.play.core.install.InstallState
    public final long eszJ2B0a() {
        return this.aXYSYCVY;
    }

    public final int hashCode() {
        int i10 = this.eszJ2B0a ^ 1000003;
        long j10 = this.aXYSYCVY;
        long j11 = this.eLbhX59K;
        return (((((((i10 * 1000003) ^ ((int) (j10 ^ (j10 >>> 32)))) * 1000003) ^ ((int) ((j11 >>> 32) ^ j11))) * 1000003) ^ this.zDWsfFRp) * 1000003) ^ this.ivfTYNl.hashCode();
    }

    @Override // com.google.android.play.core.install.InstallState
    public final long ivfTYNl() {
        return this.eLbhX59K;
    }

    public final String toString() {
        return "InstallState{installStatus=" + this.eszJ2B0a + ", bytesDownloaded=" + this.aXYSYCVY + ", totalBytesToDownload=" + this.eLbhX59K + ", installErrorCode=" + this.zDWsfFRp + ", packageName=" + this.ivfTYNl + "}";
    }

    @Override // com.google.android.play.core.install.InstallState
    public final String zDWsfFRp() {
        return this.ivfTYNl;
    }
}
