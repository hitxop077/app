package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class D4KLUvX extends AjKBk {
    public final String eLbhX59K;
    public final boolean ivfTYNl;
    public final ZIAa4n osx7Pl0E;
    public final boolean zDWsfFRp;

    @Override // com.google.android.gms.internal.measurement.AjKBk
    public final Q5YIo aXYSYCVY() {
        return null;
    }

    @Override // com.google.android.gms.internal.measurement.AjKBk
    public final ZIAa4n eLbhX59K() {
        return this.osx7Pl0E;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AjKBk) {
            AjKBk ajKBk = (AjKBk) obj;
            if (this.eLbhX59K.equals(ajKBk.zDWsfFRp()) && this.zDWsfFRp == ajKBk.ivfTYNl() && this.ivfTYNl == ajKBk.osx7Pl0E()) {
                ajKBk.eszJ2B0a();
                ajKBk.aXYSYCVY();
                if (this.osx7Pl0E.equals(ajKBk.eLbhX59K())) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.google.android.gms.internal.measurement.AjKBk
    public final CuakH3s9 eszJ2B0a() {
        return null;
    }

    public final int hashCode() {
        return ((((((this.eLbhX59K.hashCode() ^ 1000003) * 1000003) ^ (this.zDWsfFRp ? 1231 : 1237)) * 1000003) ^ (this.ivfTYNl ? 1231 : 1237)) * 583896283) ^ this.osx7Pl0E.hashCode();
    }

    @Override // com.google.android.gms.internal.measurement.AjKBk
    public final boolean ivfTYNl() {
        return this.zDWsfFRp;
    }

    @Override // com.google.android.gms.internal.measurement.AjKBk
    public final boolean osx7Pl0E() {
        return this.ivfTYNl;
    }

    public final String toString() {
        return "FileComplianceOptions{fileOwner=" + this.eLbhX59K + ", hasDifferentDmaOwner=" + this.zDWsfFRp + ", skipChecks=" + this.ivfTYNl + ", dataForwardingNotAllowedResolver=" + p497q7.SFMiYa.ORDER_SUMMARY_STATUS_NULL + ", multipleProductIdGroupsResolver=" + p497q7.SFMiYa.ORDER_SUMMARY_STATUS_NULL + ", filePurpose=" + String.valueOf(this.osx7Pl0E) + "}";
    }

    @Override // com.google.android.gms.internal.measurement.AjKBk
    public final String zDWsfFRp() {
        return this.eLbhX59K;
    }

    public D4KLUvX(String str, boolean z10, boolean z11, CuakH3s9 cuakH3s9, Q5YIo q5YIo, ZIAa4n zIAa4n) {
        this.eLbhX59K = str;
        this.zDWsfFRp = z10;
        this.ivfTYNl = z11;
        this.osx7Pl0E = zIAa4n;
    }
}
