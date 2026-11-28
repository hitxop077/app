package p217h2;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class RkdvoZ {
    public final String aXYSYCVY;
    public final String eLbhX59K;
    public final String eszJ2B0a;
    public final String zDWsfFRp;

    public RkdvoZ(String bankDisplayName, String ifsc, String accRefId, String bankLogoUrl) {
        Intrinsics.checkNotNullParameter(bankDisplayName, "bankDisplayName");
        Intrinsics.checkNotNullParameter(ifsc, "ifsc");
        Intrinsics.checkNotNullParameter(accRefId, "accRefId");
        Intrinsics.checkNotNullParameter(bankLogoUrl, "bankLogoUrl");
        this.eszJ2B0a = bankDisplayName;
        this.aXYSYCVY = ifsc;
        this.eLbhX59K = accRefId;
        this.zDWsfFRp = bankLogoUrl;
    }

    public final String aXYSYCVY() {
        return this.eszJ2B0a;
    }

    public final String eLbhX59K() {
        return this.zDWsfFRp;
    }

    public final String eszJ2B0a() {
        return this.eLbhX59K;
    }

    public final String zDWsfFRp() {
        return this.aXYSYCVY;
    }
}
