package com.google.android.play.core.integrity;

import java.util.Set;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class ROakya extends RFQ3AA8.N1vNRFSd {
    public final Set aXYSYCVY;
    public final String eszJ2B0a;

    public /* synthetic */ ROakya(String str, Set set, VaiTyLF vaiTyLF) {
        this.eszJ2B0a = str;
        this.aXYSYCVY = set;
    }

    @Override // com.google.android.play.core.integrity.RFQ3AA8.N1vNRFSd
    public final String aXYSYCVY() {
        return this.eszJ2B0a;
    }

    @Override // com.google.android.play.core.integrity.RFQ3AA8.N1vNRFSd
    public final Set eLbhX59K() {
        return this.aXYSYCVY;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof RFQ3AA8.N1vNRFSd) {
            RFQ3AA8.N1vNRFSd n1vNRFSd = (RFQ3AA8.N1vNRFSd) obj;
            String str = this.eszJ2B0a;
            if (str != null ? str.equals(n1vNRFSd.aXYSYCVY()) : n1vNRFSd.aXYSYCVY() == null) {
                if (this.aXYSYCVY.equals(n1vNRFSd.eLbhX59K())) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.eszJ2B0a;
        return (((str == null ? 0 : str.hashCode()) ^ 1000003) * 1000003) ^ this.aXYSYCVY.hashCode();
    }

    public final String toString() {
        return "StandardIntegrityTokenRequest{requestHash=" + this.eszJ2B0a + ", verdictOptOut=" + this.aXYSYCVY.toString() + "}";
    }
}
