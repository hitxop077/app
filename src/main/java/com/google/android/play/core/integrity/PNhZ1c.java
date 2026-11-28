package com.google.android.play.core.integrity;

import java.util.Set;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class PNhZ1c extends RFQ3AA8.N1vNRFSd.MY3jR {
    public Set aXYSYCVY;
    public String eszJ2B0a;

    @Override // com.google.android.play.core.integrity.RFQ3AA8.N1vNRFSd.MY3jR
    public final RFQ3AA8.N1vNRFSd.MY3jR aXYSYCVY(String str) {
        this.eszJ2B0a = str;
        return this;
    }

    @Override // com.google.android.play.core.integrity.RFQ3AA8.N1vNRFSd.MY3jR
    public final RFQ3AA8.N1vNRFSd.MY3jR eLbhX59K(Set set) {
        if (set == null) {
            throw new NullPointerException("Null verdictOptOut");
        }
        this.aXYSYCVY = set;
        return this;
    }

    @Override // com.google.android.play.core.integrity.RFQ3AA8.N1vNRFSd.MY3jR
    public final RFQ3AA8.N1vNRFSd eszJ2B0a() {
        Set set = this.aXYSYCVY;
        if (set != null) {
            return new ROakya(this.eszJ2B0a, set, null);
        }
        throw new IllegalStateException("Missing required properties: verdictOptOut");
    }
}
