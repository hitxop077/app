package com.google.android.play.core.integrity;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class TPlO3 extends IntegrityTokenRequest {
    public final Long aXYSYCVY;
    public final String eszJ2B0a;

    public /* synthetic */ TPlO3(String str, Long l10, Db8eU7XV db8eU7XV) {
        this.eszJ2B0a = str;
        this.aXYSYCVY = l10;
    }

    @Override // com.google.android.play.core.integrity.IntegrityTokenRequest
    public final String aXYSYCVY() {
        return this.eszJ2B0a;
    }

    public final boolean equals(Object obj) {
        Long l10;
        if (obj == this) {
            return true;
        }
        if (obj instanceof IntegrityTokenRequest) {
            IntegrityTokenRequest integrityTokenRequest = (IntegrityTokenRequest) obj;
            if (this.eszJ2B0a.equals(integrityTokenRequest.aXYSYCVY()) && ((l10 = this.aXYSYCVY) != null ? l10.equals(integrityTokenRequest.eszJ2B0a()) : integrityTokenRequest.eszJ2B0a() == null)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.play.core.integrity.IntegrityTokenRequest
    public final Long eszJ2B0a() {
        return this.aXYSYCVY;
    }

    public final int hashCode() {
        int iHashCode = this.eszJ2B0a.hashCode() ^ 1000003;
        Long l10 = this.aXYSYCVY;
        return (iHashCode * 1000003) ^ (l10 == null ? 0 : l10.hashCode());
    }

    public final String toString() {
        return "IntegrityTokenRequest{nonce=" + this.eszJ2B0a + ", cloudProjectNumber=" + this.aXYSYCVY + "}";
    }
}
